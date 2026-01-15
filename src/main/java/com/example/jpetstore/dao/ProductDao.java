package com.example.jpetstore.dao;

import com.example.jpetstore.entity.Product;
import com.example.jpetstore.util.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {
    public List<Product> findByCategoryId(String categoryId) {
        String sql = "SELECT product_id, category_id, name, description FROM product WHERE category_id=? ORDER BY product_id";
        List<Product> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getString("product_id"));
                    p.setCategoryId(rs.getString("category_id"));
                    p.setName(rs.getString("name"));
                    p.setDescription(rs.getString("description"));
                    list.add(p);
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Product> searchByName(String q) {
        String sql = "SELECT product_id, category_id, name, description FROM product WHERE name LIKE ? ORDER BY product_id";
        List<Product> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + q + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getString("product_id"));
                    p.setCategoryId(rs.getString("category_id"));
                    p.setName(rs.getString("name"));
                    p.setDescription(rs.getString("description"));
                    list.add(p);
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Product findById(String productId) {
        String sql = "SELECT product_id, category_id, name, description FROM product WHERE product_id=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Product p = new Product();
                p.setProductId(rs.getString("product_id"));
                p.setCategoryId(rs.getString("category_id"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                return p;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
