package org.example.ecommerce.steps;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.example.ecommerce.model.Item;
import org.example.ecommerce.model.Order;
import org.example.ecommerce.model.User;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(locations = "classpath:application-test.properties")
public class OrderSteps {

    @LocalServerPort
    private int port;

    private Response response;
    private User user;
    private Order order;
    private boolean cancelled;


    @Before
    public void setupRestAssured() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;  // здесь port уже > 0
    }

    @Given("a registered user {string}")
    public void a_registered_user(String username) {
        user = new User(username);
        user.setName(username);

        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @When("the user creates an order with items {string}, {string}")
    public void user_creates_order_with_items(String item1, String item2) {
        String requestBody = """
                {
                    "userId": "%s",
                    "items": [
                        {"name": "%s", "quantity": 1},
                        {"name": "%s", "quantity": 1}
                    ]
                }
                """.formatted(user.getName(), item1, item2);

        response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/orders");
    }

    @When("the user creates an order with no items")
    public void user_creates_order_with_no_items() {
        String requestBody = """
                {
                    "userId": "%s",
                    "items": []
                }
                """.formatted(user.getName());

        response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/orders");
    }

    @Then("the order is created with status {string}")
    public void order_created_with_status(String expectedStatus) {
        response.then()
                .statusCode(201)
                .body("status", equalTo(expectedStatus));
    }

    @When("the user cancels the order")
    public void user_cancels_the_order() {
        response = given()
                .when()
                .post("/api/orders/12345/cancel");
    }

    @Then("the order status becomes {string}")
    public void order_status_becomes(String status) {
        response.then()
                .statusCode(200)
                .body("status", equalTo(status));
    }

    @Then("the system returns an error {string}")
    public void system_returns_error(String errorMessage) {
        response.then()
                .statusCode(400)
                .body("message", equalTo(errorMessage));
    }

    @Given("user {string} with order status {string}")
    public void user_with_order_status(String username, String status) {
        user = new User(username);
        order = new Order(List.of(new Item("Book", 1)));
        order.setStatus(status);
    }

    @When("the user tries to cancel the order")
    public void user_tries_to_cancel_order() {
        cancelled = user.cancelOrder(order);
    }

    @Then("cancellation fails and status remains {string}")
    public void cancellation_fails_status_remains(String expectedStatus) {
        assertEquals(expectedStatus, order.getStatus());
        assertFalse(cancelled);
    }
}
