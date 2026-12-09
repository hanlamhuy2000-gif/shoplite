package com.shoplite.order;

import com.shoplite.product.Product;

public class Sale {
    private final Product product;
    private final int quantity;
    private final OrderStatus status;

    public Sale(Product product, int quantity, OrderStatus status) {

        if (product == null) {
            throw new IllegalArgumentException("product can't be null");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("quantity can't be below 1, your input is " + quantity);
        }
        if (status == null) {
            throw new IllegalArgumentException("Status can't be null");
        }
        this.product = product;
        this.quantity = quantity;
        this.status = status;
    }

    public Product getProduct() {
        return this.product;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public OrderStatus getStatus() {
        return this.status;
    }

    public long lineTotal() {

        return product.getPrice() * quantity;
    }

}

