package com.shoplite.inventory;

import com.shoplite.product.Product;

public class OutOfStockException extends RuntimeException {
    private final Product product;
    private final int requested;
    private final int available;

    public OutOfStockException(Product product, int requested, int available) {
        super("Out of stock: " + product.getName() + " (requested " + requested + ", available " + available + ")");
        this.product = product;
        this.requested = requested;
        this.available = available;
    }

    public Product getProduct() {
        return product;
    }

    public int getRequested() {
        return requested;
    }

    public int getAvailable() {
        return available;
    }
}
