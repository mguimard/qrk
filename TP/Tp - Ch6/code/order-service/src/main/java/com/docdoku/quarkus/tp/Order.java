package com.docdoku.quarkus.tp;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record Order(
        @JsonProperty("id") Long id,
        @JsonProperty("content") String customer,
        @JsonProperty("dish") String dish,
        @JsonProperty("quantity") int quantity) {
}