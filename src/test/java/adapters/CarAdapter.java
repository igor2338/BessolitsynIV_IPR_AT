package adapters;

import dto.api.Car;
import io.qameta.allure.Step;
import io.restassured.mapper.ObjectMapperType;

public class CarAdapter extends BaseAdapter {

    private static String token;

    private String token() {
        if (token == null) {
            token = getToken();
        }
        return token;
    }

    public Car createCar(Car car) {
        //getToken();
        return getSpec()
                .log().all()
                .body(gson.toJson(car))
                .header("Authorization", "Bearer " + token())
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
        getToken();
        return getSpec()
                .when()
                .header("Authorization", "Bearer " + token)
                .get(BASE_URI + ApiEndpoints.CARS + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(Car.class);
    }

    @Step("Отправка put запроса для обновления данных автомобиля по id: {id}")
    public Car updateCar(Car car, long id) {
        getToken();
        return getSpec()
                .body(gson.toJson(car))
                .when()
                .header("Authorization", "Bearer " + token)
                .put(BASE_URI + ApiEndpoints.CARS + id)
                .then()
                .log().all()
                .statusCode(202)
                .extract()
                .as(Car.class);
    }

    @Step("Отправка delete запроса для удаления автомобиля по id: {id}")
    public Car deleteCar(long id) {
        getToken();
        return getSpec()
                .when()
                .header("Authorization", "Bearer " + token)
                .delete(BASE_URI + ApiEndpoints.CARS + id)
                .then()
                .log().all()
                .statusCode(204)
                .extract()
                .as(Car.class, ObjectMapperType.GSON);
    }
}
