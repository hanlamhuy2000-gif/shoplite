package com.shoplite.practice;

import com.shoplite.product.ProductRepository;

import java.sql.SQLException;

public class RepositoryDemo {
    public static void main(String[] args) throws SQLException {
        ProductRepository pr = new ProductRepository(
                "jdbc:postgresql://localhost:5432/shoplite",
                "postgres",
                System.getenv("SHOPLITE_DB_PASSWORD"));


        System.out.println(pr.findBySku("SHOE-009").map(p -> p.toString()).orElse("not found"));
        System.out.println(pr.findBySku("NOPE-999").map(p -> p.toString()).orElse("not found"));

        System.out.println(pr.findBySku("NOPE' OR '1'='1").map(p -> p.toString()).orElse("not found"));
        System.out.println(pr.findBySku("NOPE' UNION SELECT full_name, 0 FROM customers --").map(p -> p.toString()).orElse("not found"));
    }

}