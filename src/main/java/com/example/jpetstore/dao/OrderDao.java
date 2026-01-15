package com.example.jpetstore.dao;

import com.example.jpetstore.entity.Order;
import com.example.jpetstore.entity.OrderLine;
import com.example.jpetstore.util.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {
    public long insertOrder(Connection conn, Order order) {
        String sql = "INSERT INTO orders(username,total_amount,ship_address1,ship_address2,created_at) VALUES(?,?,?,?,NOW())";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, order.getUsername());
            ps.setBigDecimal(2, order.getTotalAmount());
            ps.setString(3, order.getShipAddress1());
            ps.setString(4, order.getShipAddress2());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getLong(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void insertOrderLines(Connection conn, long orderId, List<OrderLine> lines) {
        String sql = "INSERT INTO order_line(order_id,line_no,item_id,quantity,unit_price) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (OrderLine l : lines) {
                ps.setLong(1, orderId);
                ps.setInt(2, l.getLineNo());
                ps.setString(3, l.getItemId());
                ps.setInt(4, l.getQuantity());
                ps.setBigDecimal(5, l.getUnitPrice());
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Order> findOrdersByUsername(String username) {
        String sql = "SELECT order_id, username, total_amount, ship_address1, ship_address2, created_at FROM orders WHERE username=? ORDER BY order_id DESC";
        List<Order> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order o = new Order();
                    o.setOrderId(rs.getLong("order_id"));
                    o.setUsername(rs.getString("username"));
                    o.setTotalAmount(rs.getBigDecimal("total_amount"));
                    o.setShipAddress1(rs.getString("ship_address1"));
                    o.setShipAddress2(rs.getString("ship_address2"));
                    o.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    list.add(o);
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Order findOrderWithLines(long orderId) {
        String sqlOrder = "SELECT order_id, username, total_amount, ship_address1, ship_address2, created_at FROM orders WHERE order_id=?";
        String sqlLines = "SELECT ol.order_id, ol.line_no, ol.item_id, ol.quantity, ol.unit_price, i.product_id, i.name, i.description, i.list_price, i.quantity AS stock " +
                "FROM order_line ol JOIN item i ON ol.item_id=i.item_id WHERE ol.order_id=? ORDER BY ol.line_no";

        try (Connection conn = DbUtil.getConnection()) {
            Order o;
            try (PreparedStatement ps = conn.prepareStatement(sqlOrder)) {
                ps.setLong(1, orderId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return null;
                    }
                    o = new Order();
                    o.setOrderId(rs.getLong("order_id"));
                    o.setUsername(rs.getString("username"));
                    o.setTotalAmount(rs.getBigDecimal("total_amount"));
                    o.setShipAddress1(rs.getString("ship_address1"));
                    o.setShipAddress2(rs.getString("ship_address2"));
                    o.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                }
            }

            List<OrderLine> lines = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(sqlLines)) {
                ps.setLong(1, orderId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        OrderLine l = new OrderLine();
                        l.setOrderId(rs.getLong("order_id"));
                        l.setLineNo(rs.getInt("line_no"));
                        l.setItemId(rs.getString("item_id"));
                        l.setQuantity(rs.getInt("quantity"));
                        l.setUnitPrice(rs.getBigDecimal("unit_price"));

                        com.example.jpetstore.entity.Item item = new com.example.jpetstore.entity.Item();
                        item.setItemId(rs.getString("item_id"));
                        item.setProductId(rs.getString("product_id"));
                        item.setName(rs.getString("name"));
                        item.setDescription(rs.getString("description"));
                        item.setListPrice(rs.getBigDecimal("list_price"));
                        item.setQuantity(rs.getInt("stock"));
                        l.setItem(item);

                        lines.add(l);
                    }
                }
            }
            o.setLines(lines);
            return o;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void decreaseStock(Connection conn, String itemId, int delta) {
        String sql = "UPDATE item SET quantity = quantity - ? WHERE item_id=? AND quantity >= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, delta);
            ps.setString(2, itemId);
            ps.setInt(3, delta);
            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new IllegalStateException("Insufficient stock for item: " + itemId);
            }
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
