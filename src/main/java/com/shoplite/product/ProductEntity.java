package com.shoplite.product;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sku;
    private String name;
    private Long price;
    private Long categoryId;
    private Integer stock;

    protected ProductEntity() {
        // required by JPA
    }

    public ProductEntity(String sku, String name, Long price, Long categoryId, Integer stock) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.categoryId = categoryId;
        this.stock = stock;
    }

    public void update(String name, Long price, Long categoryId, Integer stock) {
        this.name = name;
        this.price = price;
        this.categoryId = categoryId;
        this.stock = stock;
    }

    // getters: let IntelliJ write them (see below)
    public Long getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public Long getPrice() {
        return price;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public Integer getStock() {
        return stock;
    }


}