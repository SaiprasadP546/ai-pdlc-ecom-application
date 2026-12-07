package com.ecommerce.order.store;

import com.ecommerce.order.model.CreateOrderRequest;
import com.ecommerce.order.model.OrderItem;
import com.ecommerce.order.model.OrderRecord;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderStore {
    private final Map<String, Integer> stock = Map.of(
            "p1", 10,
            "p2", 25,
            "p3", 15
    );
    private final Map<String, OrderRecord> orders = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public synchronized OrderRecord create(CreateOrderRequest request) {
        if (request.items() == null || request.items().isEmpty()) {
            throw new IllegalArgumentException("Order items must not be empty");
        }

        for (OrderItem item : request.items()) {
            if (item.productId() == null || item.productId().isBlank()) {
                throw new IllegalArgumentException("Product ID must not be blank");
            }
            if (item.quantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive");
            }
            Integer available = stock.get(item.productId());
            if (available == null) {
                throw new NoSuchElementException("Product not found: " + item.productId());
            }
            if (item.quantity() > available) {
                throw new IllegalStateException("Insufficient stock");
            }
        }

        String id = "o" + sequence.getAndIncrement();
        List<OrderItem> items = List.copyOf(request.items());
        OrderRecord order = new OrderRecord(id, items, "CREATED");
        orders.put(id, order);
        return order;
    }

    public Collection<OrderRecord> findAll() {
        return orders.values();
    }

    public OrderRecord findById(String id) {
        OrderRecord order = orders.get(id);
        if (order == null) {
            throw new NoSuchElementException("Order not found: " + id);
        }
        return order;
    }
}
