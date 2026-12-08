package com.example.baitapc12_01.data;

import com.example.baitapc12_01.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public Product getProduct(String code) throws SQLException {
        String sql = "SELECT code, description, price FROM products WHERE code = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public List<Product> getAllProducts() throws SQLException {
        String sql = "SELECT code, description, price FROM products ORDER BY code";
        List<Product> products = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                products.add(map(rs));
            }
        }
        return products;
    }

    private Product map(ResultSet rs) throws SQLException {
        return new Product(rs.getString("code"),
                rs.getString("description"),
                rs.getDouble("price"));
    }
}
