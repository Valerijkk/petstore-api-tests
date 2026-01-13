package io.petstore.api;

import io.petstore.client.ApiClient;
import io.petstore.model.Order;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class StoreApi {
    private final ApiClient client;

    public StoreApi(ApiClient client) {
        this.client = client;
    }

    public Response inventory() {
        return given().spec(client.spec())
                .when()
                .get("/store/inventory");
    }

    public Response placeOrder(Order order) {
        return given().spec(client.spec())
                .body(order)
                .when()
                .post("/store/order");
    }

    public Response getOrder(long orderId) {
        return given().spec(client.spec())
                .when()
                .get("/store/order/{orderId}", orderId);
    }

    public Response deleteOrder(long orderId) {
        return given().spec(client.spec())
                .when()
                .delete("/store/order/{orderId}", orderId);
    }
}
