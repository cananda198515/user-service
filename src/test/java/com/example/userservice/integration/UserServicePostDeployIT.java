package com.example.userservice.integration;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Post-deployment smoke tests that hit a live base URL.
 *
 * <p>Excluded from the default {@code mvn test} run. Run after deploying with:
 * <pre>
 *   mvn failsafe:integration-test failsafe:verify -DbaseUrl=http://localhost:8080
 * </pre>
 * or:
 * <pre>
 *   mvn verify -Dgroups=post-deployment -DexcludedGroups= -DbaseUrl=http://host:port
 * </pre>
 */
@Tag("post-deployment")
class UserServicePostDeployIT {

    private static String baseUrl;

    @BeforeAll
    static void configure() {
        baseUrl = System.getProperty("baseUrl", System.getenv().getOrDefault("BASE_URL", "http://localhost:8080"));
        RestAssured.baseURI = baseUrl;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    void createUser_thenGetUser() {
        String email = "deploy-" + UUID.randomUUID() + "@example.com";
        Map<String, String> body = Map.of(
                "name", "Deploy User",
                "email", email
        );

        Integer userId = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/users")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("name", equalTo("Deploy User"))
                .body("email", equalTo(email))
                .extract()
                .path("id");

        given()
                .when()
                .get("/api/users/{id}", userId)
                .then()
                .statusCode(200)
                .body("id", equalTo(userId))
                .body("name", equalTo("Deploy User"))
                .body("email", equalTo(email));
    }

    @Test
    void getUser_returns404_forUnknownId() {
        given()
                .when()
                .get("/api/users/{id}", 9_999_999L)
                .then()
                .statusCode(404)
                .body("status", equalTo(404));
    }

    @Test
    void createUser_rejectsInvalidPayload() {
        Map<String, String> body = Map.of(
                "name", "",
                "email", "not-an-email"
        );

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/users")
                .then()
                .statusCode(400)
                .body("status", equalTo(400));
    }

    @Test
    void createUser_rejectsDuplicateEmail() {
        String email = "dup-" + UUID.randomUUID() + "@example.com";
        Map<String, String> body = Map.of(
                "name", "First User",
                "email", email
        );

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/users")
                .then()
                .statusCode(201)
                .body("id", greaterThan(0));

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/users")
                .then()
                .statusCode(409);
    }
}
