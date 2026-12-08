package jdbc;

import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;

class JdbcTest {

    private Connection connection;
    private static final DbConfig cfg = ConfigFactory.create(DbConfig.class);

    @BeforeEach
    void setUp() throws SQLException {
        String url = cfg.dbUrl();
        String user = cfg.dbUser();
        String pass = cfg.dbPassword();

        assertNotNull(url, "dbUrl не задан в config.properties");
        assertNotNull(user, "dbUser не задан в config.properties");
        assertNotNull(pass, "dbPassword не задан в config.properties");

        connection = DriverManager.getConnection(url, user, pass);

        try (Statement stmt = connection.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS users");
            stmt.execute("""
                        CREATE TABLE users (
                            id SERIAL PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            age INT NOT NULL
                        )
                    """);
        }
    }

    @AfterEach
    void tearDown() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            try (Statement stmt = connection.createStatement()) {
                stmt.execute("DROP TABLE IF EXISTS users");
            } finally {
                connection.close();
            }
        }
    }

    @Test
    void shouldInsertAndReadUserInRealPostgres() throws SQLException {
        String insertSql = "INSERT INTO users (name, age) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(insertSql)) {
            ps.setString(1, "Игорь");
            ps.setInt(2, 24);
            assertEquals(1, ps.executeUpdate());
        }

        String selectSql = "SELECT name, age FROM users WHERE name = ?";
        try (PreparedStatement ps = connection.prepareStatement(selectSql)) {
            ps.setString(1, "Игорь");
            try (ResultSet rs = ps.executeQuery()) {
                assertTrue(rs.next());
                assertEquals("Игорь", rs.getString("name"));
                assertEquals(24, rs.getInt("age"));
            }
        }
    }
}