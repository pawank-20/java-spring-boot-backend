package com.example.slow.auth;

import jakarta.validation.constraints.NotBlank;

/** Credentials submitted to log in. Both fields are required. */
public record LoginRequest(
        @NotBlank(message = "username cannot be blank") String username,
        @NotBlank(message = "password cannot be blank") String password) {
}
