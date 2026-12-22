package tests.api;

import adapters.CarAdapter;
import dto.api.Car;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Owner("Бессолицын Игорь")
public class CarTest {

    private CarAdapter carAdapter;
    private long createdId;

    @BeforeMethod
    public void setUp() {
        carAdapter = new CarAdapter();
    }

    @Test(description = "Тест создания нового автомобиля через API")
    @Description("Проверка успешного создания автомобиля с валидными данными")
    public void createCar() {
        Car car = ApiTestFactory.aCar()
                .engineType("Diesel")
                .mark("Toyota")
                .model("Karina")
                .build();
        Car rs = carAdapter.createCar(car);
        createdId = rs.getId();
        Assert.assertEquals(rs.getModel(), "Karina");
    }

    @Test(description = "Тест получения данных об автомобиле")
    @Description("Проверка корректности получения данных созданного автомобиля по его ID")
    public void getCar() {
        Car car = ApiTestFactory.aCar()
                .engineType("Diesel")
                .mark("Toyota")
                .model("Karina")
                .build();
        long id = carAdapter.createCar(car).getId();

        Car get = carAdapter.getCar(id);
        Assert.assertEquals(get.getModel(), "Karina");
    }

    @Test(description = "Тест обновления данных автомобиля")
    @Description("Проверка изменения модели автомобиля с 'Karina' на 'Corolla' через API")
    public void updateCar() {
        Car car = ApiTestFactory.aCar()
                .engineType("Diesel")
                .mark("Toyota")
                .model("Karina")
                .build();
        long id = carAdapter.createCar(car).getId();

        Car updated = ApiTestFactory.aCar()
                .engineType("Diesel")
                .mark("Toyota")
                .model("Corolla")
                .build();
        Car result = carAdapter.updateCar(updated, id);
        Assert.assertEquals(result.getModel(), "Corolla");
    }

    @Test(description = "Тест удаления автомобиля")
    @Description("Проверка успешного удаления автомобиля из системы по его ID")
    public void deleteCar() {
        Car car = ApiTestFactory.aCar()
                .engineType("Diesel")
                .mark("Toyota")
                .model("Karina")
                .build();
        long id = carAdapter.createCar(car).getId();

        carAdapter.deleteCar(id);
    }

    @AfterMethod
    public void tearDown() {
        if (createdId != 0) {
            carAdapter.deleteCar(createdId);
            createdId = 0;
        }
    }
}