package adapters;

import dto.api.User;
import io.qameta.allure.Step;
import io.restassured.mapper.ObjectMapperType;

public class UserAdapter extends BaseAdapter {

    private static String token;

    private String token() {
        if (token == null) {
            token = getToken();
        }
        return token;
    }

    @Step("Отправка post запроса для создания пользователя: {user}")
    public User createUser(User user) {
        //getToken();
        return getSpec()
                .log().all()
                .body(gson.toJson(user))
                .header("Authorization", "Bearer " + token())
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
        //getToken();
        return getSpec()
                .when()
                .header("Authorization", "Bearer " + token)
                .get(BASE_URI + ApiEndpoints.USERS + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(User.class);
    }

    @Step("Отправка put запроса для обновления данных пользователя по id: {id}")
    public User updateUser(User user, long id) {
        getToken();
        return getSpec()
                .body(gson.toJson(user))
                .when()
                .header("Authorization", "Bearer " + token)
                .put(BASE_URI + ApiEndpoints.USERS + id)
                .then()
                .log().all()
                .statusCode(202)
                .extract()
                .as(User.class);
    }

    @Step("Отправка delete запроса для удаления пользователя по id: {id}")
    public User deleteUser(long id) {
        getToken();
        return getSpec()
                .when()
                .header("Authorization", "Bearer " + token)
                .delete(BASE_URI + ApiEndpoints.USERS + id)
                .then()
                .log().all()
                .statusCode(204)
                .extract()
                .as(User.class, ObjectMapperType.GSON);
    }

}
