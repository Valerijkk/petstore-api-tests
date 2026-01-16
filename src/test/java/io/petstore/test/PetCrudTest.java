package io.petstore.test;

import io.petstore.model.Pet;
import io.petstore.util.TestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PetCrudTest extends BaseApiTest {

    private long petId;
    private Pet petPayload;

    @BeforeEach
    void setUp() {
        petId = TestData.randomId();
        petPayload = TestData.pet(petId, "Dog_" + petId, "available");
        trackPet(petId);
    }

    @Test
    @Tag("smoke")
    @Tag("pet")
    void shouldCreateReadUpdateAndDeletePet() {
        Pet created = petApi.create(petPayload)
                .then()
                .statusCode(200)
                .extract().as(Pet.class);

        assertThat(created.id()).isEqualTo(petId);
        assertThat(created.status()).isEqualTo("available");

        Pet fetched = petApi.get(petId)
                .then()
                .statusCode(200)
                .extract().as(Pet.class);

        assertThat(fetched.id()).isEqualTo(petId);
        assertThat(fetched.name()).isEqualTo(petPayload.name());

        Pet updatedPayload = fetched
                .withName(fetched.name() + "_updated")
                .withStatus("sold");

        Pet updated = petApi.update(updatedPayload)
                .then()
                .statusCode(200)
                .extract().as(Pet.class);

        assertThat(updated.id()).isEqualTo(petId);
        assertThat(updated.status()).isEqualTo("sold");

        petApi.delete(petId)
                .then()
                .statusCode(200);

        petApi.get(petId)
                .then()
                .statusCode(404);
    }
}
