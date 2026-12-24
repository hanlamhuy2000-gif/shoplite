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