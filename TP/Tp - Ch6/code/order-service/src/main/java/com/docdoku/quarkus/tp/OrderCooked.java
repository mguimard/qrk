package com.docdoku.quarkus.tp;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record OrderCooked(
        @JsonProperty("id") Long id,
        @JsonProperty("ms") double ms) {
}