package jdbc;

import lombok.extern.slf4j.Slf4j;
import org.aeonbits.owner.ConfigFactory;

import java.sql.*;
import java.util.Properties;

@Slf4j
public class DBConnection implements AutoCloseable {
    private static final DbConfig cfg = ConfigFactory.create(DbConfig.class);
    private static final String USER = cfg.dbUser(),
            PASSWORD = cfg.dbPassword(),
            URL = cfg.dbUrl();

    private ResultSet result = null;
    private Connection connect = null;
    private Statement statement = null;

    public void connect() {
        try {
            Properties properties = new Properties();
            properties.setProperty("user", USER);
            properties.setProperty("password", PASSWORD);
            connect = DriverManager.getConnection(URL, properties);
            log.info("Connection DB");
            statement = connect.createStatement();
        } catch (SQLException e) {
            log.error("Соединение к БД не установлено", e);
        }
    }

    public ResultSet select(String query) {
        try {
            return statement.executeQuery(query);
        } catch (SQLException e) {
            log.error("Ошибка выполнения запроса: {}", query, e);
            return null;
        }
    }

    public void close() {
        if (result != null) {
            try {
                result.close();
            } catch (SQLException e) {
                log.error("Ошибка при закрытии result", e);
            }
            result = null;
        }

        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                log.error("Ошибка при закрытии statement", e);
            }
            statement = null;
        }

        if (connect != null) {
            try {
                log.info("Connection close");
                connect.close();
            } catch (SQLException e) {
                log.error("Ошибка при закрытии connect", e);
            }
            connect = null;
        }
    }
}
