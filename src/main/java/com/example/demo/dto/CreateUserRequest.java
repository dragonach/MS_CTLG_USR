package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank @Size(max = 100)
        @Pattern(regexp = "^[\\p{L}\\p{M}]+(?:[ .'-][\\p{L}\\p{M}]+)*$",
                message = "must contain only letters, spaces, apostrophes, hyphens, or periods")
        String name,
        @NotNull @Positive @Max(110) Integer age,
        @NotBlank @Size(min = 3, max = 50)
        @Pattern(regexp = "^[A-Za-z0-9._-]+$",
                message = "must contain only letters, numbers, periods, underscores, or hyphens")
        String username,
        @NotBlank @Size(min = 8, max = 72) String password) {
}