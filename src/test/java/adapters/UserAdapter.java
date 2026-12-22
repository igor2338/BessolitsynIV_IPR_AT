package adapters;

import dto.api.User;
import io.qameta.allure.Step;
import io.restassured.mapper.ObjectMapperType;

public class UserAdapter extends BaseAdapter {

    @Step("Отправка post запроса для создания пользователя: {user}")
    public User createUser(User user) {
        return getSpec()
                .log().all()
                .body(user)
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .when()
                .post(BASE_URI + ApiEndpoints.USERS)
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(User.class);
    }

    @Step("Отправка get запроса для получения данных пользователя по id: {id}")
    public User getUser(long id) {
        return getSpec()
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .get(BASE_URI + ApiEndpoints.USERS + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(User.class);
    }

    @Step("Отправка put запроса для обновления данных пользователя по id: {id}")
    public User updateUser(User user, long id) {
        return getSpec()
                .body(user)
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .put(BASE_URI + ApiEndpoints.USERS + id)
                .then()
                .log().all()
                .statusCode(202)
                .extract()
                .as(User.class);
    }

    @Step("Отправка delete запроса для удаления пользователя по id: {id}")
    public User deleteUser(long id) {
        return getSpec()
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .delete(BASE_URI + ApiEndpoints.USERS + id)
                .then()
                .log().all()
                .statusCode(204)
                .extract()
                .as(User.class, ObjectMapperType.GSON);
    }
}