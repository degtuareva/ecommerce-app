package org.example.ecommerce;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EcommerceApiTest {

    @LocalServerPort
    int port;

    @BeforeAll
    static void setupBase() {
        RestAssured.baseURI = "http://localhost";
    }

    @BeforeEach
    void setupPort() {
        RestAssured.port = port;
    }

    @Test
    void createOrderApiTest() {
        String requestBody = """
                {
                    "userId": "user1",
                    "items": [
                        {"name": "Book", "quantity": 1}
                    ]
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/orders")
                .then()
                .statusCode(201)
                .body("status", equalTo("Created"))
                .body("items.size()", greaterThan(0));
    }

    @Test
    void cancelOrderApiTest() {
        given()
                .when()
                .post("/api/orders/12345/cancel")
                .then()
                .statusCode(200)
                .body("status", equalTo("Cancelled"));
    }
}
