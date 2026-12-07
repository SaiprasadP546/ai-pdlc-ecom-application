package com.ecommerce.cart.store;

import com.ecommerce.cart.model.Cart;
import com.ecommerce.cart.model.CartItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CartStore {
    private final Map<String, Integer> stock = Map.of(
            "p1", 10,
            "p2", 25,
            "p3", 15
    );
    private final Map<String, CartItem> items = new ConcurrentHashMap<>();

    public Cart getCart() {
        return new Cart("cart-1", List.copyOf(new ArrayList<>(items.values())));
    }

    public synchronized Cart addItem(String productId, int quantity) {
        validateProductAndQuantity(productId, quantity);
        int existing = items.containsKey(productId) ? items.get(productId).quantity() : 0;
        validateStock(productId, existing + quantity);
        items.put(productId, new CartItem(productId, existing + quantity));
        return getCart();
    }

    public synchronized Cart updateItem(String productId, int quantity) {
        validateProductAndQuantity(productId, quantity);
        if (!items.containsKey(productId)) {
            throw new NoSuchElementException("Cart item not found: " + productId);
        }
        validateStock(productId, quantity);
        items.put(productId, new CartItem(productId, quantity));
        return getCart();
    }

    public synchronized Cart removeItem(String productId) {
        if (!items.containsKey(productId)) {
            throw new NoSuchElementException("Cart item not found: " + productId);
        }
        items.remove(productId);
        return getCart();
    }

    private void validateProductAndQuantity(String productId, int quantity) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID must not be blank");
        }
        if (!stock.containsKey(productId)) {
            throw new NoSuchElementException("Product not found: " + productId);
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    private void validateStock(String productId, int quantity) {
        if (quantity > stock.get(productId)) {
            throw new IllegalStateException("Insufficient stock");
        }
    }
}
