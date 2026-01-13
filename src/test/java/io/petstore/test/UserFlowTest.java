package io.petstore.test;

import io.petstore.model.User;
import io.petstore.util.TestData;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UserFlowTest extends BaseApiTest {

    @Test
    @Tag("user")
    void shouldCreateLoginUpdateLogoutAndDeleteUser() {
        String username = TestData.unique("user");
        String password = TestData.unique("pass");
        long userId = TestData.randomId();

        User user = TestData.user(userId, username, password);

        userApi.create(user)
                .then()
                .statusCode(200);

        User created = userApi.get(username)
                .then()
                .statusCode(200)
                .extract().as(User.class);

        assertThat(created.username()).isEqualTo(username);
        assertThat(created.id()).isEqualTo(userId);

        // login is GET with query params
        String loginMessage = userApi.login(username, password)
                .then()
                .statusCode(200)
                .extract().path("message");

        assertThat(loginMessage).isNotBlank();

        User updatedPayload = created.withFirstName("UpdatedFirst").withLastName("UpdatedLast");

        userApi.update(username, updatedPayload)
                .then()
                .statusCode(200);

        User updated = userApi.get(username)
                .then()
                .statusCode(200)
                .extract().as(User.class);

        assertThat(updated.firstName()).isEqualTo("UpdatedFirst");
        assertThat(updated.lastName()).isEqualTo("UpdatedLast");

        userApi.logout()
                .then()
                .statusCode(200);

        userApi.delete(username)
                .then()
                .statusCode(200);

        userApi.get(username)
                .then()
                .statusCode(404);
    }
}
