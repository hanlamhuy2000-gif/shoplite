package com.shoplite.product;

import java.util.Objects;

public class Product {
    private final String name;
    private final long price;

    public Product(String name, long price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank, got: '" + name + "'");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative, got: " + price);
        }

        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " (" + price + " VND)";
    }

    public String getName() {
        return this.name;
    }

    public long getPrice() {
        return this.price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return price == product.price && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }
}