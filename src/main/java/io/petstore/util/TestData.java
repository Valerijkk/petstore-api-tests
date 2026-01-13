package io.petstore.util;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import io.petstore.model.*;

public final class TestData {
    private TestData() {}

    public static long randomId() {
        // Petstore uses "long" ids; UUID hash keeps it random-ish but positive.
        long v = Math.abs(UUID.randomUUID().getMostSignificantBits());
        return v == 0 ? 1 : v;
    }

    public static String unique(String prefix) {
        return prefix + "_" + UUID.randomUUID().toString().replace("-", "");
    }

    public static Pet pet(long id, String name, String status) {
        return new Pet(
                id,
                new Category(1L, "category"),
                name,
                List.of("https://example.test/photo.png"),
                List.of(new Tag(1L, "tag")),
                status
        );
    }

    public static Order order(long orderId, long petId) {
        return new Order(
                orderId,
                petId,
                2,
                OffsetDateTime.now().plusDays(1),
                "placed",
                false
        );
    }

    public static User user(long id, String username, String password) {
        return new User(
                id,
                username,
                "First",
                "Last",
                username + "@example.test",
                password,
                "+10000000000",
                0
        );
    }
}
