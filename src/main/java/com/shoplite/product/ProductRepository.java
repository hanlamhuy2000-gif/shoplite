package com.shoplite.product;

import java.sql.*;
import java.util.Optional;

public class ProductRepository {
    private final String url;
    private final String user;
    private final String password;

    public ProductRepository(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public Optional<Product> findBySku(String sku) throws SQLException {
        String sql = "SELECT name, price FROM products WHERE sku = ?";
        System.out.println("Running SQL: " + sql + "   with sku = [" + sku + "]");

        /*try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return Optional.of(new Product(rs.getString("name"), rs.getLong("price")));
            }
            return Optional.empty();
        }*/

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sku);            // value for the 1st "?"

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Product(rs.getString("name"), rs.getLong("price")));
                }
                return Optional.empty();
            }
        }
    }
}
