package com.shoplite.product;

public record Product(String name, long price) {

    public Product {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank, got: '" + name + "'");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative, got: " + price);
        }
    }

    @Override
    public String toString() {
        return name + " (" + price + " VND)";
    }
}