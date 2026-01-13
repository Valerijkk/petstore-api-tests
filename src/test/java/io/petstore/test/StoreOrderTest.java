package io.petstore.test;

import io.petstore.model.Order;
import io.petstore.model.Pet;
import io.petstore.util.TestData;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class StoreOrderTest extends BaseApiTest {

    @Test
    @Tag("store")
    void shouldPlaceGetAndDeleteOrder() {
        long petId = TestData.randomId();
        Pet pet = TestData.pet(petId, "OrderPet_" + petId, "available");
        petApi.create(pet).then().statusCode(200);

        long orderId = TestData.randomId();
        Order order = TestData.order(orderId, petId);

        Order placed = storeApi.placeOrder(order)
                .then()
                .statusCode(200)
                .extract().as(Order.class);

        assertThat(placed.id()).isEqualTo(orderId);
        assertThat(placed.petId()).isEqualTo(petId);

        Order fetched = storeApi.getOrder(orderId)
                .then()
                .statusCode(200)
                .extract().as(Order.class);

        assertThat(fetched.id()).isEqualTo(orderId);

        storeApi.deleteOrder(orderId)
                .then()
                .statusCode(200);

        // inventory endpoint returns map: status -> count
        Map<String, Integer> inventory = storeApi.inventory()
                .then()
                .statusCode(200)
                .extract().as(Map.class);

        assertThat(inventory).isNotEmpty();

        // cleanup pet
        petApi.delete(petId);
    }
}
