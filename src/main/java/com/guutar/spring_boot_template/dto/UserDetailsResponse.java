package com.guutar.spring_boot_template.dto;

public record UserDetailsResponse(
    String uid,
    String email,
    boolean emailVerified,
    String name,
    String picture) {
}
