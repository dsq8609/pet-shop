package com.example.jpetstore.controller;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.service.CartService;
import com.example.jpetstore.service.OrderService;
import com.example.jpetstore.util.WebUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/checkout"})
public class CheckoutServlet extends BaseServlet {
    private final CartService cartService = new CartService();
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        Account user = WebUtil.currentUser(req);
        req.setAttribute("cart", cartService.getCart(user.getUsername()));
        req.setAttribute("account", user);
        forward(req, resp, "checkout.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws java.io.IOException {
        Account user = WebUtil.currentUser(req);
        String ship1 = trim(req.getParameter("shipAddress1"));
        String ship2 = trim(req.getParameter("shipAddress2"));

        try {
            long orderId = orderService.placeOrder(user.getUsername(), ship1, ship2);
            resp.sendRedirect(req.getContextPath() + "/order?id=" + orderId);
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("cart", cartService.getCart(user.getUsername()));
            req.setAttribute("account", user);
            forward(req, resp, "checkout.jsp");
        }
    }

    private String trim(String s) {
        if (s == null) {
            return null;
        }
        s = s.trim();
        return s.isEmpty() ? null : s;
    }
}
