package io.petstore.api;

import io.petstore.client.ApiClient;
import io.petstore.model.Pet;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetApi {
    private final ApiClient client;

    public PetApi(ApiClient client) {
        this.client = client;
    }

    public Response create(Pet pet) {
        return given().spec(client.spec())
                .body(pet)
                .when()
                .post("/pet");
    }

    public Response get(long petId) {
        return given().spec(client.spec())
                .when()
                .get("/pet/{petId}", petId);
    }

    public Response update(Pet pet) {
        return given().spec(client.spec())
                .body(pet)
                .when()
                .put("/pet");
    }

    public Response delete(long petId) {
        return given().spec(client.spec())
                .when()
                .delete("/pet/{petId}", petId);
    }

    public Response findByStatus(String... statuses) {
        // supports multiple query params: ?status=available&status=pending
        return given().spec(client.spec())
                .queryParam("status", (Object[]) statuses)
                .when()
                .get("/pet/findByStatus");
    }
}
