package io.petstore.test;

import io.petstore.model.User;
import io.petstore.util.TestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UserFlowTest extends BaseApiTest {

    private String username;
    private String password;
    private long userId;
    private User userPayload;

    @BeforeEach
    void setUp() {
        username = TestData.unique("user");
        password = TestData.unique("pass");
        userId = TestData.randomId();
        userPayload = TestData.user(userId, username, password);

        trackUser(username);
    }

    @Test
    @Tag("user")
    void shouldCreateLoginUpdateLogoutAndDeleteUser() {
        userApi.create(userPayload)
                .then()
                .statusCode(200);

        User created = userApi.get(username)
                .then()
                .statusCode(200)
                .extract().as(User.class);

        assertThat(created.username()).isEqualTo(username);
        assertThat(created.id()).isEqualTo(userId);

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
