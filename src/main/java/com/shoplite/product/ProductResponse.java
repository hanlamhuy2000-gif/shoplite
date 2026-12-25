package com.shoplite.product;

public record ProductResponse(Long id, String sku, String name, Long price, Long categoryId, Integer stock) {

    static ProductResponse from(ProductEntity entity) {
        return new ProductResponse(entity.getId(), entity.getSku(), entity.getName(), entity.getPrice(), entity.getCategoryId(), entity.getStock());

    }
}
