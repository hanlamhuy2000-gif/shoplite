package com.shoplite.product;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ProductCatalog {

    private final Map<String, Product> product = new HashMap<>();

    public void add(String sku, Product product) {
        if (sku == null) {
            throw new IllegalArgumentException("sku must not be null");
        }
        if (product == null) {
            throw new IllegalArgumentException("product must not be null");
        }

        this.product.put(sku, product);
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(product.get(sku));
    }

}
