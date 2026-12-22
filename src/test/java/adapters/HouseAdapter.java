package adapters;

import dto.api.House;
import io.qameta.allure.Step;
import io.restassured.mapper.ObjectMapperType;

public class HouseAdapter extends BaseAdapter {

    @Step("Отправка post запроса для создания дома: {house}")
    public House createHouse(House house) {
        return getSpec()
                .log().all()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .body(house)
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
        return getSpec()
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .get(BASE_URI + ApiEndpoints.HOUSES + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(House.class);
    }

    @Step("Отправка put запроса для обновления данных дома по id: {id}")
    public House updateHouse(House house, long id) {
        return getSpec()
                .body(house)
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .put(BASE_URI + ApiEndpoints.HOUSES + id)
                .then()
                .log().all()
                .statusCode(202)
                .extract()
                .as(House.class);
    }

    @Step("Отправка delete запроса для удаления дома по id: {id}")
    public House deleteHouse(long id) {
        return getSpec()
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .delete(BASE_URI + ApiEndpoints.HOUSES + id)
                .then()
                .log().all()
                .statusCode(204)
                .extract()
                .as(House.class, ObjectMapperType.GSON);
    }
}