package adapters;

import dto.api.Car;
import io.qameta.allure.Step;
import io.restassured.mapper.ObjectMapperType;

public class CarAdapter extends BaseAdapter {

    public Car createCar(Car car) {
        return getSpec()
                .log().all()
                .body(car)
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .when()
                .post(BASE_URI + ApiEndpoints.CARS)
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .as(Car.class);
    }

    @Step("Отправка get запроса для получения данных об автомобиля по id: {id}")
    public Car getCar(long id) {
        return getSpec()
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .get(BASE_URI + ApiEndpoints.CARS + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(Car.class);
    }

    @Step("Отправка put запроса для обновления данных автомобиля по id: {id}")
    public Car updateCar(Car car, long id) {
        return getSpec()
                .body(car)
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .put(BASE_URI + ApiEndpoints.CARS + id)
                .then()
                .log().all()
                .statusCode(202)
                .extract()
                .as(Car.class);
    }

    @Step("Отправка delete запроса для удаления автомобиля по id: {id}")
    public Car deleteCar(long id) {
        return getSpec()
                .when()
                .header(AUTH_HEADER, BEARER_PREFIX + getValidToken())
                .delete(BASE_URI + ApiEndpoints.CARS + id)
                .then()
                .log().all()
                .statusCode(204)
                .extract()
                .as(Car.class, ObjectMapperType.GSON);
    }
}