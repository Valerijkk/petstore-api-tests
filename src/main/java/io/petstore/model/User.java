package io.petstore.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record User(
        Long id,
        String username,
        String firstName,
        String lastName,
        String email,
        String password,
        String phone,
        Integer userStatus
) {
    public User withFirstName(String newFirstName) {
        return new User(id, username, newFirstName, lastName, email, password, phone, userStatus);
    }

    public User withLastName(String newLastName) {
        return new User(id, username, firstName, newLastName, email, password, phone, userStatus);
    }
}
