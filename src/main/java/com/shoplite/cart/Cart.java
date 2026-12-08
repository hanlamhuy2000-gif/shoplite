package com.shoplite.cart;

import com.shoplite.product.Product;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final Map<Product, Integer> items = new HashMap<>();

    public void add(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product can't be null ");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity can't be less than 1 , your input:" + quantity);
        }
        int current = items.getOrDefault(product, 0);
        int updated = current + quantity;
        items.put(product, updated);
    }

    public void remove(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product can't be null ");
        }
        items.remove(product);
    }

    public long subtotal() {
        long total = 0;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            total += product.getPrice() * quantity;

        }
        return total;
    }

    public Map<Product, Integer> getItems() {
        return Map.copyOf(items);
    }

    public int lineCount() {
        return items.size();
    }
}