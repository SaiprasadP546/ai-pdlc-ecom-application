package com.ecommerce.order.model;

import java.util.List;

public record OrderRecord(String id, List<OrderItem> items, String status) {}
