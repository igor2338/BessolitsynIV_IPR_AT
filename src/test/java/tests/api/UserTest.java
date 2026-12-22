package tests.api;

import adapters.UserAdapter;
import dto.api.User;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import jdbc.DBConnection;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
@Owner("Бессолицын Игорь")
public class UserTest {

    private UserAdapter userAdapter;
    private long createdId;

    @BeforeMethod
    public void setUp() {
        userAdapter = new UserAdapter();
    }

    @Test(description = "Создание нового пользователя с проверкой в БД")
    @Description("Тест создает пользователя: имя 'Jo', фамилия 'MO', возраст 20, баланс 20000. "
            + "После создания проверяет данные в таблице person через JDBC.")
    public void createUser() throws SQLException {
        User user = ApiTestFactory.aUser()
                .age(20)
                .sex("MALE")
                .firstName("Jo")
                .secondName("MO")
                .money(20000)
                .build();
        User rs = userAdapter.createUser(user);
        createdId = rs.getId();
        Assert.assertEquals(rs.getFirstName(), "Jo");

        try (DBConnection connection = new DBConnection()) {
            connection.connect();
            ResultSet res = connection.select(
                    "SELECT COUNT(*) FROM person WHERE id = " + createdId);
            Assert.assertTrue(res.next(), "Запись с id " + createdId + " должна существовать");
            Assert.assertEquals(res.getInt(1), 1, "В person должна быть ровно одна запись с таким id");
        }
    }

    @Test(description = "Получение данных пользователя по ID")
    @Description("Проверка корректности получения данных пользователя через API. Ожидаемое имя - 'Jo'.")
    public void getUser() {
        User user = ApiTestFactory.aUser()
                .age(20)
                .sex("MALE")
                .firstName("Jo")
                .secondName("MO")
                .money(20000)
                .build();
        long id = userAdapter.createUser(user).getId();

        User get = userAdapter.getUser(id);
        Assert.assertEquals(get.getFirstName(), "Jo");
    }

    @Test(description = "Обновление данных пользователя")
    @Description("Изменение имени пользователя с 'Jo' на 'Jo Jo' и проверка обновления через API.")
    public void updateUser() {
        User user = ApiTestFactory.aUser()
                .age(20)
                .sex("MALE")
                .firstName("Jo")
                .secondName("MO")
                .money(20000)
                .build();
        long id = userAdapter.createUser(user).getId();

        User updated = ApiTestFactory.aUser()
                .age(20)
                .sex("MALE")
                .firstName("Jo Jo")
                .secondName("MO")
                .money(20000)
                .build();
        User result = userAdapter.updateUser(updated, id);
        Assert.assertEquals(result.getFirstName(), "Jo Jo");
    }

    @Test(description = "Удаление пользователя")
    @Description("Проверка удаления пользователя по ID через API.")
    public void deleteUser() {
        User user = ApiTestFactory.aUser()
                .age(20)
                .sex("MALE")
                .firstName("Jo")
                .secondName("MO")
                .money(20000)
                .build();
        long id = userAdapter.createUser(user).getId();

        userAdapter.deleteUser(id);
    }

    @AfterMethod
    public void tearDown() {
        if (createdId != 0) {
            userAdapter.deleteUser(createdId);
            createdId = 0;
        }
    }
}