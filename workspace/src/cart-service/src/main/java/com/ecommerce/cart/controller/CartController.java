package com.ecommerce.cart.controller;

import com.ecommerce.cart.model.AddCartItemRequest;
import com.ecommerce.cart.model.Cart;
import com.ecommerce.cart.model.UpdateCartItemRequest;
import com.ecommerce.cart.store.CartStore;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartStore store;

    public CartController(CartStore store) {
        this.store = store;
    }

    @GetMapping
    public Cart getCart() {
        return store.getCart();
    }

    @PostMapping("/items")
    public Cart addItem(@Valid @RequestBody AddCartItemRequest request) {
        return store.addItem(request.productId(), request.quantity());
    }

    @PutMapping("/items/{productId}")
    public Cart updateItem(
            @PathVariable String productId,
            @Valid @RequestBody UpdateCartItemRequest request
    ) {
        return store.updateItem(productId, request.quantity());
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeItem(@PathVariable String productId) {
        store.removeItem(productId);
        return ResponseEntity.noContent().build();
    }
}
