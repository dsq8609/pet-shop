package com.example.jpetstore.dao;

import com.example.jpetstore.entity.CartItem;
import com.example.jpetstore.entity.Item;
import com.example.jpetstore.util.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CartDao {
    public List<CartItem> findCartItems(String username) {
        String sql = "SELECT c.username, c.item_id, c.quantity, c.unit_price, c.updated_at, " +
                "i.product_id, i.name AS item_name, i.description AS item_desc, i.list_price, i.quantity AS stock " +
                "FROM cart_item c JOIN item i ON c.item_id=i.item_id WHERE c.username=? ORDER BY c.updated_at DESC";
        List<CartItem> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CartItem ci = new CartItem();
                    ci.setUsername(rs.getString("username"));
                    ci.setItemId(rs.getString("item_id"));
                    ci.setQuantity(rs.getInt("quantity"));
                    ci.setUnitPrice(rs.getBigDecimal("unit_price"));
                    ci.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());

                    Item item = new Item();
                    item.setItemId(rs.getString("item_id"));
                    item.setProductId(rs.getString("product_id"));
                    item.setName(rs.getString("item_name"));
                    item.setDescription(rs.getString("item_desc"));
                    item.setListPrice(rs.getBigDecimal("list_price"));
                    item.setQuantity(rs.getInt("stock"));

                    ci.setItem(item);
                    list.add(ci);
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void upsert(String username, String itemId, int quantity, java.math.BigDecimal unitPrice) {
        String sql = "INSERT INTO cart_item(username,item_id,quantity,unit_price,updated_at) VALUES(?,?,?,?,NOW()) " +
                "ON DUPLICATE KEY UPDATE quantity=VALUES(quantity), unit_price=VALUES(unit_price), updated_at=NOW()";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, itemId);
            ps.setInt(3, quantity);
            ps.setBigDecimal(4, unitPrice);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void remove(String username, String itemId) {
        String sql = "DELETE FROM cart_item WHERE username=? AND item_id=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, itemId);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void clear(String username) {
        String sql = "DELETE FROM cart_item WHERE username=?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
