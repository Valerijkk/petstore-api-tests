package io.petstore.test;

import io.petstore.model.Pet;
import io.petstore.util.TestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

public class PetSearchTest extends BaseApiTest {

    private long p1;
    private long p2;

    @BeforeEach
    void setUp() {
        p1 = TestData.randomId();
        p2 = TestData.randomId();

        trackPet(p1);
        trackPet(p2);

        petApi.create(TestData.pet(p1, "Pet_" + p1, "available")).then().statusCode(200);
        petApi.create(TestData.pet(p2, "Pet_" + p2, "pending")).then().statusCode(200);
    }

    @Test
    @Tag("pet")
    void shouldFindPetsByMultipleStatuses() {
        Pet[] found = petApi.findByStatus("available", "pending")
                .then()
                .statusCode(200)
                .extract().as(Pet[].class);

        Set<Long> ids = Arrays.stream(found)
                .map(Pet::id)
                .filter(id -> id != null)
                .collect(Collectors.toSet());

        assertThat(ids).contains(p1, p2);
    }
}
