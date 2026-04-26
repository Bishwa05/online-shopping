package com.example.onlineshopping.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequest(
        @NotBlank String name,
        @NotBlank String description,
        @NotNull @Min(1) Double price,
        @Min(0) Integer stock
) {
}
