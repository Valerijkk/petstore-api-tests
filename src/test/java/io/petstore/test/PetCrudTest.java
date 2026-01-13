package io.petstore.test;

import io.petstore.model.Pet;
import io.petstore.util.TestData;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PetCrudTest extends BaseApiTest {

    @Test
    @Tag("smoke")
    @Tag("pet")
    void shouldCreateReadUpdateAndDeletePet() {
        long petId = TestData.randomId();
        Pet pet = TestData.pet(petId, "Dog_" + petId, "available");

        Pet created = petApi.create(pet)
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
        assertThat(fetched.name()).isEqualTo(pet.name());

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

        // after delete the pet should not exist
        petApi.get(petId)
                .then()
                .statusCode(404);
    }
}
