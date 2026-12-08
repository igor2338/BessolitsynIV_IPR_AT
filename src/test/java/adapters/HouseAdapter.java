package adapters;

import dto.api.House;
import io.qameta.allure.Step;
import io.restassured.mapper.ObjectMapperType;

public class HouseAdapter extends BaseAdapter {

    private static String token;

    private String token() {
        if (token == null) {
            token = getToken();
        }
        return token;
    }

    @Step("Отправка post запроса для создания дома: {house}")
    public House createHouse(House house) {
        getToken();
        return getSpec()
                .log().all()
                .header("Authorization", "Bearer " + token())
                .body(gson.toJson(house))
                .when()
                .post(BASE_URI + ApiEndpoints.HOUSES)
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(House.class);
    }

    @Step("Отправка get запроса для получения данных о доме по id: {id}")
    public House getHouse(long id) {
        getToken();
        return getSpec()
                .when()
                .header("Authorization", "Bearer " + token)
                .get(BASE_URI + ApiEndpoints.HOUSES + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(House.class);
    }

    @Step("Отправка put запроса для обновления данных дома по id: {id}")
    public House updateHouse(House house, long id) {
        getToken();
        return getSpec()
                .body(gson.toJson(house))
                .when()
                .header("Authorization", "Bearer " + token)
                .put(BASE_URI + ApiEndpoints.HOUSES + id)
                .then()
                .log().all()
                .statusCode(202)
                .extract()
                .as(House.class);
    }

    @Step("Отправка delete запроса для удаления дома по id: {id}")
    public House deleteHouse(long id) {
        getToken();
        return getSpec()
                .when()
                .header("Authorization", "Bearer " + token)
                .delete(BASE_URI + ApiEndpoints.HOUSES + id)
                .then()
                .log().all()
                .statusCode(204)
                .extract()
                .as(House.class, ObjectMapperType.GSON);
    }

}
