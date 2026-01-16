package io.petstore.test;

import io.petstore.model.Order;
import io.petstore.model.Pet;
import io.petstore.util.TestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class StoreOrderTest extends BaseApiTest {

    private long petId;
    private Pet petPayload;

    @BeforeEach
    void setUp() {
        petId = TestData.randomId();
        petPayload = TestData.pet(petId, "OrderPet_" + petId, "available");

        trackPet(petId);

        petApi.create(petPayload)
                .then()
                .statusCode(200);
    }

    @Test
    @Tag("store")
    void shouldPlaceGetAndDeleteOrder() {
        long orderId = TestData.randomId();
        Order orderPayload = TestData.order(orderId, petId);

        trackOrder(orderId);

        Order placed = storeApi.placeOrder(orderPayload)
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

        Map<String, Integer> inventory = storeApi.inventory()
                .then()
                .statusCode(200)
                .extract().as(Map.class);

        assertThat(inventory).isNotEmpty();
    }
}
