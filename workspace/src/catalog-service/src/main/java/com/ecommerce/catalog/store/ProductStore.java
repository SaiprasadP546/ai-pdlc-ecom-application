package com.ecommerce.catalog.store;

import com.ecommerce.catalog.model.Product;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ProductStore {
    private final Map<String, Product> products = new ConcurrentHashMap<>();

    public ProductStore() {
        products.put("p1", new Product("p1", "Laptop", 999.99, 10));
        products.put("p2", new Product("p2", "Headphones", 149.50, 25));
        products.put("p3", new Product("p3", "Keyboard", 79.99, 15));
    }

    public Collection<Product> findAll() {
        return products.values();
    }

    public Product findById(String id) {
        Product product = products.get(id);
        if (product == null) {
            throw new NoSuchElementException("Product not found: " + id);
        }
        return product;
    }

    public synchronized Product reserve(String id, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        Product product = findById(id);
        if (quantity > product.stock()) {
            throw new IllegalStateException("Insufficient stock");
        }

        Product updated = new Product(
                product.id(),
                product.name(),
                product.price(),
                product.stock() - quantity
        );
        products.put(id, updated);
        return updated;
    }
}
