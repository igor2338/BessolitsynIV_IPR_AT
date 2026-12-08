package apitestdata;

import dto.api.Car;

public class CarTestData {
    public static final String DEFAULT_ENGINE_TYPE = "GASOLINE";
    public static final int DEFAULT_ID = 0;
    public static final String DEFAULT_MARK = "";
    public static final String DEFAULT_MODEL = "";
    public static final double DEFAULT_PRICE = 0;

    private CarTestData() {
    }

    public static Car defaultCar() {
        return Car.builder()
                .engineType(DEFAULT_ENGINE_TYPE)
                .id(DEFAULT_ID)
                .engineType(DEFAULT_MARK)
                .model(DEFAULT_MODEL)
                .price(DEFAULT_PRICE)
                .build();
    }
}
