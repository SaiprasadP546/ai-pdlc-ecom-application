package com.ecommerce.order.controller;

import com.ecommerce.order.model.CreateOrderRequest;
import com.ecommerce.order.model.OrderRecord;
import com.ecommerce.order.store.OrderStore;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderStore store;

    public OrderController(OrderStore store) {
        this.store = store;
    }

    @GetMapping
    public Collection<OrderRecord> listOrders() {
        return store.findAll();
    }

    @GetMapping("/{id}")
    public OrderRecord getOrder(@PathVariable String id) {
        return store.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderRecord createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return store.create(request);
    }
}
