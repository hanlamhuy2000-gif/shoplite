package com.shoplite.product;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ProductCatalog {
    // a private final Map from SKU (String) to Product, starting empty
    private final Map<String, Product> product = new HashMap<>();

    public void add(String sku, Product product) {
        // guard: sku must not be null       → which exception?
        if (sku == null) {
            throw new IllegalArgumentException("sku must not be null");
        }
        // guard: product mus t not be null   → which exception?
        if (product == null) {
            throw new IllegalArgumentException("product must not be null");
        }
        // put the product into the map under its sku
        this.product.put(sku, product);
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(product.get(sku));
    }

}
