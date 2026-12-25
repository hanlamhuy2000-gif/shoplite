package com.shoplite.product;

public record ProductRequest(String sku, String name, Long price, Long categoryId, Integer stock) {
}
