package adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dto.api.AuthResponse;
import dto.api.Login;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class BaseAdapter {

    protected static String user;
    protected static String password;

    protected static final String AUTH_HEADER = "Authorization";
    protected static final String BEARER_PREFIX = "Bearer ";
    protected static final String BASE_URI;
    protected static final boolean LOG_ENABLED;
    private static final long TOKEN_LIFETIME_SECONDS = 5 * 60;

    static {
        Properties properties = new Properties();
        try (InputStream input = BaseAdapter.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Файл config.properties не найден!");
            }
            properties.load(input);
            BASE_URI = properties.getProperty("base.uri").trim();
            LOG_ENABLED = Boolean.parseBoolean(properties.getProperty("log.enabled", "false"));
            user = properties.getProperty("user");
            password = properties.getProperty("password");
            if (user == null || password == null) {
                throw new RuntimeException("Не заданы user / password в config.properties");
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении config.properties", e);
        }
    }

    private static String token;
    private static Instant expiresAt;
    private static final long TOKEN_REFRESH_BUFFER_SECONDS = 30;

    protected static synchronized String getValidToken() {
        if (token == null || isExpired()) {
            refreshToken();
        }
        return token;
    }

    private static boolean isExpired() {
        if (expiresAt == null) {
            return true;
        }
        return Instant.now().isAfter(expiresAt.minusSeconds(TOKEN_REFRESH_BUFFER_SECONDS));
    }

    private static synchronized void refreshToken() {
        AuthorizationAdapter authorizationAdapter = new AuthorizationAdapter();
        Login loginRequest = Login.builder()
                .username(user)
                .password(password)
                .build();
        AuthResponse response = authorizationAdapter.authorization(loginRequest);
        token = response.getAccessToken();
        expiresAt = Instant.now().plusSeconds(TOKEN_LIFETIME_SECONDS);
    }

    public Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .create();

    public RequestSpecification getSpec() {
        RequestSpecification requestSpec = given().contentType(ContentType.JSON);
        if (LOG_ENABLED) {
            requestSpec.log().method();
            requestSpec.log().uri();
            requestSpec.log().body();
        }
        return requestSpec;
    }
}