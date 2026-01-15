package com.example.jpetstore.service;

import com.example.jpetstore.dao.CartDao;
import com.example.jpetstore.dao.OrderDao;
import com.example.jpetstore.entity.CartItem;
import com.example.jpetstore.entity.Order;
import com.example.jpetstore.entity.OrderLine;
import com.example.jpetstore.util.DbUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final CartDao cartDao = new CartDao();
    private final OrderDao orderDao = new OrderDao();

    public long placeOrder(String username, String shipAddress1, String shipAddress2) {
        List<CartItem> cart = cartDao.findCartItems(username);
        if (cart.isEmpty()) {
            throw new IllegalStateException("cart is empty");
        }

        BigDecimal total = BigDecimal.ZERO;
        List<OrderLine> lines = new ArrayList<>();
        int lineNo = 1;
        for (CartItem ci : cart) {
            OrderLine l = new OrderLine();
            l.setLineNo(lineNo++);
            l.setItemId(ci.getItemId());
            l.setQuantity(ci.getQuantity());
            l.setUnitPrice(ci.getUnitPrice());
            lines.add(l);
            total = total.add(ci.getUnitPrice().multiply(BigDecimal.valueOf(ci.getQuantity())));
        }

        Order order = new Order();
        order.setUsername(username);
        order.setTotalAmount(total);
        order.setShipAddress1(shipAddress1);
        order.setShipAddress2(shipAddress2);
        order.setLines(lines);

        try (Connection conn = DbUtil.getConnection()) {
            conn.setAutoCommit(false);
            try {
                for (OrderLine l : lines) {
                    orderDao.decreaseStock(conn, l.getItemId(), l.getQuantity());
                }

                long orderId = orderDao.insertOrder(conn, order);
                orderDao.insertOrderLines(conn, orderId, lines);

                cartDao.clear(username);

                conn.commit();
                return orderId;
            } catch (Exception e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Order> listOrders(String username) {
        return orderDao.findOrdersByUsername(username);
    }

    public Order getOrder(long orderId) {
        return orderDao.findOrderWithLines(orderId);
    }
}
