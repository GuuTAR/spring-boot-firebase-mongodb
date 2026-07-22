package com.guutar.spring_boot_template.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LoginResponse(
    String token,
    @JsonProperty("expires_in") int expiresIn) {
}
