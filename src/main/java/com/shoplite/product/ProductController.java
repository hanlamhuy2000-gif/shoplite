package com.shoplite.product;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/api/products/{sku}")
    public ResponseEntity<ProductResponse> getBySku(@PathVariable String sku) {
        return ResponseEntity.of(productService.findBySku(sku));
    }

    @GetMapping("/api/products")
    public List<ProductResponse> getAll() {
        return productService.findAll();
    }

    @PostMapping("/api/products")
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request) {
        try {
            ProductResponse created = productService.create(request);
            return ResponseEntity
                    .created(URI.create("/api/products/" + created.sku()))
                    .body(created);
        } catch (IllegalStateException | DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PutMapping("/api/products/{sku}")
    public ResponseEntity<ProductResponse> update(@PathVariable String sku,
                                                  @RequestBody ProductRequest request) {
        return ResponseEntity.of(productService.update(sku, request));
    }

    @DeleteMapping("/api/products/{sku}")
    public ResponseEntity<Void> delete(@PathVariable String sku) {
        try {
            if (productService.delete(sku)) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}
