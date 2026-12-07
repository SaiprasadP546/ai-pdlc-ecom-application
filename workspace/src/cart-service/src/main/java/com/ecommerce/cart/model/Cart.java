package com.ecommerce.cart.model;

import java.util.List;

public record Cart(String id, List<CartItem> items) {}
