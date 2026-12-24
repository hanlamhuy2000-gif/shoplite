package com.shoplite.product;

import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Optional<Product> findBySku(String sku) throws SQLException {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKJ must not be blank");
        }
        return productRepository.findBySku(sku)
                .map(entity -> new Product(entity.getName(), entity.getPrice()));
    }
}
