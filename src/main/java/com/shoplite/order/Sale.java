package com.shoplite.order;

import com.shoplite.product.Product;

public class Sale {
    private final Product product;
    private final int quantity;
    private final OrderStatus status;

    public Sale(Product product, int quantity, OrderStatus status) {
        if (quantity < 1) {
            throw new IllegalStateException("quantity cant be below 1, your is " + quantity);
        }
        if (product == null) {
            throw new IllegalStateException("product cant be null");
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
        long total = getProduct().getPrice() * quantity;
        return total;
    }

}

