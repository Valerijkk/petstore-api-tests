package io.petstore.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Pet(
        Long id,
        Category category,
        String name,
        List<String> photoUrls,
        List<Tag> tags,
        String status
) {
    public Pet withStatus(String newStatus) {
        return new Pet(id, category, name, photoUrls, tags, newStatus);
    }

    public Pet withName(String newName) {
        return new Pet(id, category, newName, photoUrls, tags, status);
    }
}
