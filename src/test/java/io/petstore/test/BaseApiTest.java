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
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseApiTest {
    protected static PetApi petApi;
    protected static StoreApi storeApi;
    protected static UserApi userApi;

    @BeforeAll
    static void beforeAll() {
        // Configure RestAssured to use our Jackson mapper (OffsetDateTime, etc.)
        RestAssured.config = RestAssured.config().objectMapperConfig(
                ObjectMapperConfig.objectMapperConfig()
                        .defaultObjectMapperType(ObjectMapperType.JACKSON_2)
                        .jackson2ObjectMapperFactory((cls, charset) -> JacksonSupport.mapper())
        );

        // Print request/response only if a validation fails (plus optional verbose mode via Config.httpDebug()).
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        ApiClient client = new ApiClient(Config.baseUrl(), Config.httpDebug(), System.out);

        petApi = new PetApi(client);
        storeApi = new StoreApi(client);
        userApi = new UserApi(client);
    }
}
