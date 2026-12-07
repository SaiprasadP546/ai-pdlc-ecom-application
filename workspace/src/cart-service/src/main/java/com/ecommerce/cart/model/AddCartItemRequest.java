package com.ecommerce.cart.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record AddCartItemRequest(
        @NotBlank String productId,
        @Positive int quantity
) {}
