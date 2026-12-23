package com.shoplite.product;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/api/products/{sku}")
    public ResponseEntity<Product> getBySku(@PathVariable String sku) throws SQLException {
        return ResponseEntity.of(productService.findBySku(sku));
    }
}
