package apitestdata;

import dto.api.User;

public class UserTestData {
    public static final int DEFAULT_ID = 0;
    public static final String DEFAULT_FIRST_NAME = "";
    public static final String DEFAULT_SECOND_NAME = "";
    public static final int DEFAULT_AGE = 0;
    public static final String DEFAULT_SEX = "UNKNOWN";
    public static final int DEFAULT_MONEY = 0;

    private UserTestData() {
    }

    public static User defaultUser() {
        return User.builder()
                .id(DEFAULT_ID)
                .firstName(DEFAULT_FIRST_NAME)
                .secondName(DEFAULT_SECOND_NAME)
                .age(DEFAULT_AGE)
                .sex(DEFAULT_SEX)
                .money(DEFAULT_MONEY)
                .build();
    }
}
