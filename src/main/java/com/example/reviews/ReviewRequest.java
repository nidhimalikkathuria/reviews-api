package com.example.reviews;

import jakarta.validation.constraints.*;

public record ReviewRequest(
        @NotBlank @Size(max = 255) String responseId,
        @NotNull @Min(1) @Max(5) Integer score,
        @NotBlank @Size(max = 1000) String feedback) {
}