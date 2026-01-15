package com.example.jpetstore.dao;

import com.example.jpetstore.entity.Item;
import com.example.jpetstore.util.DbUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ItemDao {
    public List<Item> findByProductId(String productId) {
        String sql = "SELECT item_id, product_id, name, description, image_url, list_price, quantity FROM item WHERE product_id=? ORDER BY item_id";
        List<Item> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Item findById(String itemId) {
        String sql = "SELECT item_id, product_id, name, description, image_url, list_price, quantity FROM item WHERE item_id=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return map(rs);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Item> searchByName(String q) {
        String sql = "SELECT item_id, product_id, name, description, image_url, list_price, quantity FROM item WHERE name LIKE ? ORDER BY item_id";
        List<Item> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + q + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Item map(ResultSet rs) {
        try {
            Item i = new Item();
            i.setItemId(rs.getString("item_id"));
            i.setProductId(rs.getString("product_id"));
            i.setName(rs.getString("name"));
            i.setDescription(rs.getString("description"));
            BigDecimal price = rs.getBigDecimal("list_price");
            i.setListPrice(price);
            i.setQuantity(rs.getInt("quantity"));
            i.setImageUrl(rs.getString("image_url"));
            return i;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
