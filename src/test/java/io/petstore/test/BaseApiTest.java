package io.petstore.test;

import io.petstore.api.PetApi;
import io.petstore.api.StoreApi;
import io.petstore.api.UserApi;
import io.petstore.client.ApiClient;
import io.petstore.client.JacksonSupport;
import io.petstore.config.Config;
import io.restassured.RestAssured;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.mapper.ObjectMapperType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import java.util.LinkedHashSet;
import java.util.Set;

public abstract class BaseApiTest {
    protected static PetApi petApi;
    protected static StoreApi storeApi;
    protected static UserApi userApi;

    private final Set<Long> petsToCleanup = new LinkedHashSet<>();
    private final Set<Long> ordersToCleanup = new LinkedHashSet<>();
    private final Set<String> usersToCleanup = new LinkedHashSet<>();

    @BeforeAll
    static void beforeAll() {
        RestAssured.config = RestAssured.config().objectMapperConfig(
                ObjectMapperConfig.objectMapperConfig()
                        .defaultObjectMapperType(ObjectMapperType.JACKSON_2)
                        .jackson2ObjectMapperFactory((cls, charset) -> JacksonSupport.mapper())
        );

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        ApiClient client = new ApiClient(Config.baseUrl(), Config.httpDebug(), System.out);

        petApi = new PetApi(client);
        storeApi = new StoreApi(client);
        userApi = new UserApi(client);
    }

    @AfterEach
    void tearDown() {
        cleanupTrackedResources();
    }

    protected void trackPet(long petId) {
        petsToCleanup.add(petId);
    }

    protected void trackOrder(long orderId) {
        ordersToCleanup.add(orderId);
    }

    protected void trackUser(String username) {
        if (username != null && !username.isBlank()) {
            usersToCleanup.add(username);
        }
    }

    protected void cleanupTrackedResources() {
        for (Long orderId : ordersToCleanup) {
            safeDeleteOrder(orderId);
        }
        for (Long petId : petsToCleanup) {
            safeDeletePet(petId);
        }
        for (String username : usersToCleanup) {
            safeDeleteUser(username);
        }

        ordersToCleanup.clear();
        petsToCleanup.clear();
        usersToCleanup.clear();
    }

    private void safeDeletePet(Long petId) {
        if (petId == null) return;
        try {
            petApi.delete(petId);
        } catch (Exception ignored) {
        }
    }

    private void safeDeleteOrder(Long orderId) {
        if (orderId == null) return;
        try {
            storeApi.deleteOrder(orderId);
        } catch (Exception ignored) {
        }
    }

    private void safeDeleteUser(String username) {
        if (username == null || username.isBlank()) return;
        try {
            userApi.delete(username);
        } catch (Exception ignored) {
        }
    }
}
