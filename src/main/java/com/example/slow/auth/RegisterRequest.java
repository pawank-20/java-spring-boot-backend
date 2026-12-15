package com.example.slow.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "username cannot be blank") String username,
        @NotBlank(message = "password cannot be blank")
        @Size(min = 8, message = "Password must have at least 8 characters.") String password) {
}
