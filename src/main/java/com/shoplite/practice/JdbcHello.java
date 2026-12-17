package com.shoplite.practice;

import java.sql.*;

public class JdbcHello {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/shoplite";
        String user = "postgres";
        String password = System.getenv("SHOPLITE_DB_PASSWORD");

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement("SELECT count(*) FROM products");
             ResultSet rs = stmt.executeQuery()) {

            rs.next();
            long count = rs.getLong(1);
            System.out.println("Products in database: " + count);
        }
    }
}
