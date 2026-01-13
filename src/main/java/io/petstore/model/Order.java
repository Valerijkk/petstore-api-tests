package io.petstore.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.OffsetDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Order(
        Long id,
        Long petId,
        Integer quantity,
        OffsetDateTime shipDate,
        String status,
        Boolean complete
) {}
