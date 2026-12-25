package com.shoplite.product;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(ProductResponse::from)
                .toList();
    }

    public Optional<ProductResponse> findBySku(String sku) {
        // keep your blank-SKU guard here
        return productRepository.findBySku(sku).map(ProductResponse::from);
    }

    public ProductResponse create(ProductRequest request) {
        if (productRepository.findBySku(request.sku()).isPresent()) {
            throw new IllegalStateException("SKU already exists: " + request.sku());
        }
        ProductEntity entity = new ProductEntity(request.sku(), request.name(),
                request.price(), request.categoryId(), request.stock());
        ProductEntity saved = productRepository.save(entity);
        return ProductResponse.from(saved);
    }


}
