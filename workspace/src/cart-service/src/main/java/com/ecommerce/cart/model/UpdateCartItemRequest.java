package com.ecommerce.cart.model;

import jakarta.validation.constraints.Positive;

public record UpdateCartItemRequest(@Positive int quantity) {}
