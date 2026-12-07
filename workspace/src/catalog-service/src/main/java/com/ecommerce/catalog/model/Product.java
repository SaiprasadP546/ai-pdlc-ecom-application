package com.ecommerce.catalog.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record Product(
        @NotBlank String id,
        @NotBlank String name,
        @Positive double price,
        @Min(0) int stock
) {}
