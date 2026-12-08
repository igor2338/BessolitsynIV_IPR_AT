package tests.api;

import dto.api.Car;
import dto.api.House;
import dto.api.User;

public final class ApiTestFactory {
    private ApiTestFactory() {
    }

    public static House.HouseBuilder aHouse() {
        return House.builder();
    }

    public static Car.CarBuilder aCar() {
        return Car.builder();
    }

    public static User.UserBuilder aUser() {
        return User.builder();
    }
}
