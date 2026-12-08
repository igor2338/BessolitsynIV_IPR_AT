package adapters;

import dto.api.AuthResponse;
import dto.api.Login;
import io.restassured.mapper.ObjectMapperType;

public class AuthorizationAdapter extends BaseAdapter {
    public AuthResponse authorization(Login login) {
        Login loginRequest = Login.builder()
                .username(user)
                .password(password)
                .build();
        return getSpec()
                .body(gson.toJson(login))
                .when()
                .post(BASE_URI + "/login")
                .then()
                .statusCode(202)
                .extract()
                .as(AuthResponse.class, ObjectMapperType.GSON);
    }
}
