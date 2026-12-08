package adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dto.api.AuthResponse;
import dto.api.Login;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.parsing.Parser;
import io.restassured.specification.RequestSpecification;
import tests.ui.BaseTest;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class BaseAdapter extends BaseTest {

    protected static String token;
    protected static final String BASE_URI;
    protected static final boolean LOG_ENABLED;

    static {
        RestAssured.defaultParser = Parser.JSON;

        Properties properties = new Properties();
        try (InputStream input = BaseAdapter.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Файл config.properties не найден!");
            }
            properties.load(input);
            BASE_URI = properties.getProperty("base.uri").trim();
            LOG_ENABLED = Boolean.parseBoolean(properties.getProperty("log.enabled", "false"));
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении config.properties", e);
        }
    }

    public Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .create();

    public RequestSpecification spec = getSpec();

    public RequestSpecification getSpec() {
        RequestSpecification requestSpec =
                given()
                        .contentType(ContentType.JSON);
        if (LOG_ENABLED) {
            requestSpec.log().method();
            requestSpec.log().uri();
            requestSpec.log().body();
        }
        return requestSpec;
    }

    public String getToken() {
        AuthorizationAdapter authorizationAdapter = new AuthorizationAdapter();
        Login loginRequest = Login.builder()
                .username(user)
                .password(password)
                .build();
        AuthResponse response = authorizationAdapter.authorization(loginRequest);
        return response.getAccessToken();
    }
}
