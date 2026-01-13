package io.petstore.api;

import io.petstore.client.ApiClient;
import io.petstore.model.User;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {
    private final ApiClient client;

    public UserApi(ApiClient client) {
        this.client = client;
    }

    public Response create(User user) {
        return given().spec(client.spec())
                .body(user)
                .when()
                .post("/user");
    }

    public Response get(String username) {
        return given().spec(client.spec())
                .when()
                .get("/user/{username}", username);
    }

    public Response update(String username, User user) {
        return given().spec(client.spec())
                .body(user)
                .when()
                .put("/user/{username}", username);
    }

    public Response delete(String username) {
        return given().spec(client.spec())
                .when()
                .delete("/user/{username}", username);
    }

    public Response login(String username, String password) {
        // Example of method with multiple query params
        return given().spec(client.spec())
                .queryParam("username", username)
                .queryParam("password", password)
                .when()
                .get("/user/login");
    }

    public Response logout() {
        return given().spec(client.spec())
                .when()
                .get("/user/logout");
    }
}
