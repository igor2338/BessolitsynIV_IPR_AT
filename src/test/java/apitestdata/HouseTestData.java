package apitestdata;

import dto.api.House;
import dto.api.Lodger;
import dto.api.ParkingPlace;

import java.util.List;

public class HouseTestData {
    public static final int DEFAULT_ID = 0;
    public static final int DEFAULT_FLOOR_COUNT = 1;
    public static final int DEFAULT_PRICE = 0;
    public static final int DEFAULT_PARKING_ID = 2;
    public static final boolean DEFAULT_PARKING_IS_WARM = true;
    public static final boolean DEFAULT_PARKING_IS_COVERED = false;
    public static final int DEFAULT_PARKING_PLACES_COUNT = 412;
    public static final int DEFAULT_LODGER_ID = 32;
    public static final String DEFAULT_LODGER_FIRST_NAME = "Tom";
    public static final String DEFAULT_LODGER_SECOND_NAME = "O`Nil";
    public static final int DEFAULT_LODGER_AGE = 44;
    public static final String DEFAULT_LODGER_SEX = "MALE";

    private HouseTestData() {
    }

    public static House defaultHouse() {
        return House.builder()
                .id(DEFAULT_ID)
                .floorCount(DEFAULT_FLOOR_COUNT)
                .price(DEFAULT_PRICE)
                .parkingPlaces(List.of(ParkingPlace.builder()
                        .id(DEFAULT_PARKING_ID)
                        .isWarm(DEFAULT_PARKING_IS_WARM)
                        .isCovered(DEFAULT_PARKING_IS_COVERED)
                        .placesCount(DEFAULT_PARKING_PLACES_COUNT)
                        .build()))
                .lodgers(List.of(Lodger.builder()
                        .id(DEFAULT_LODGER_ID)
                        .firstName(DEFAULT_LODGER_FIRST_NAME)
                        .secondName(DEFAULT_LODGER_SECOND_NAME)
                        .age(DEFAULT_LODGER_AGE)
                        .sex(DEFAULT_LODGER_SEX)
                        .build()))
                .build();
    }
}
