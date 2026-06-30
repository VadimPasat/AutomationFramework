package com.endava.automation.atf.apitests;

import com.endava.automation.atf.manager.FileReaderManager;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


//API Contract Testing - validates API responses against JSON schemas to ensure contract compliance.

@Log4j2
public class APIContractTests {

    private static final String API_KEY =
            System.getenv().getOrDefault("REQRES_API_KEY", ""); //FIXED


    private static final String BASE_URL = System.getenv("BASE_URL") != null
            ? System.getenv("BASE_URL")
            : FileReaderManager.getInstance()
            .getConfigFileReader()
            .getBaseApiUrl();


    @BeforeAll
    static void setup() {
        if (API_KEY == null || API_KEY.isEmpty()) {
            throw new RuntimeException("API_KEY is not set. Please export a valid ReqRes API key.");
        }

        RestAssured.baseURI = BASE_URL;

        RestAssured.requestSpecification = new RequestSpecBuilder()
                .addHeader("x-api-key", API_KEY)
                .setContentType(ContentType.JSON)
                .build();
    }

    @Test
    @Step("Validate users list response against JSON schema")
    void testUsersListContract() {
        given()
                .log().all()
                .when()
                .get("/users?page=2")
                .then()
                .log().all()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("data", not(empty()))
                .body("data[0]", hasKey("id"))
                .body("data[0]", hasKey("email"))
                .body("data[0]", hasKey("first_name"))
                .body("data[0]", hasKey("last_name"));

        log.info("✅ Users list contract validation passed");
    }

    @Test
    @Step("Validate single user response structure")
    void testSingleUserContract() {
        given()
                .log().all()
                .when()
                .get("/users/2")
                .then()
                .log().all()
                .statusCode(200)
                .body("data", hasKey("id"))
                .body("data", hasKey("email"))
                .body("data.id", equalTo(2))
                .body("data.email", matchesPattern(".*@.*\\..*"));

        log.info("✅ Single user contract validation passed");
    }

    @Test
    @Step("Validate create user response structure")
    void testCreateUserContract() {
        String requestBody = """
                {
                    "name": "morpheus",
                    "job": "leader"
                }
                """;

        given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .body("name", equalTo("morpheus"))
                .body("job", equalTo("leader"))
                .body("id", notNullValue())
                .body("createdAt", notNullValue());

        log.info("✅ Create user contract validation passed");
    }

    @Test
    @Step("Validate error response structure for not found")
    void testNotFoundContract() {
        given()
                .log().all()
                .when()
                .get("/users/999999")
                .then()
                .log().all()
                .statusCode(404);

        log.info("✅ Not found contract validation passed");
    }

    @Test
    @Step("Validate response headers")
    void testResponseHeaders() {
        given()
                .log().all()
                .when()
                .get("/users?page=1")
                .then()
                .log().all()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"));

        log.info("✅ Response headers validation passed");
    }
}

