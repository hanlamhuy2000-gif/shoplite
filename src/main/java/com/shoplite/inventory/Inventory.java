package com.shoplite.inventory;

import com.shoplite.product.Product;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<Product, Integer> stock = new HashMap<>();

    public void addStock(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cant be null ");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity cant be less than 1 , your input:" + quantity);
        }
        int current = stock.getOrDefault(product, 0);
        int updated = current + quantity;
        stock.put(product, updated);
    }

    public int available(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cant be null");
        }
        return stock.getOrDefault(product, 0);
    }

    public void reserve(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cant be null");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity cant be less than 1, your input: " + quantity);
        }
        int current = stock.getOrDefault(product, 0);

        if (current < quantity) {
            throw new OutOfStockException(product, quantity, current);
        }
        int updated = current - quantity;
        stock.put(product, updated);

    }
}