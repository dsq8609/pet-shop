package com.example.jpetstore.controller;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.service.CartService;
import com.example.jpetstore.util.WebUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/cart"})
public class CartServlet extends BaseServlet {
    private final CartService cartService = new CartService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        handle(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) {
        handle(req, resp);
    }

    private void handle(HttpServletRequest req, HttpServletResponse resp) {
        Account user = WebUtil.currentUser(req);
        String username = user.getUsername();

        String action = req.getParameter("action");
        if (action != null) {
            try {
                if ("add".equalsIgnoreCase(action)) {
                    String itemId = req.getParameter("itemId");
                    int qty = parseInt(req.getParameter("qty"), 1);
                    cartService.addToCart(username, itemId, qty);
                } else if ("update".equalsIgnoreCase(action)) {
                    String itemId = req.getParameter("itemId");
                    int qty = parseInt(req.getParameter("qty"), 1);
                    cartService.updateQuantity(username, itemId, qty);
                } else if ("remove".equalsIgnoreCase(action)) {
                    String itemId = req.getParameter("itemId");
                    cartService.remove(username, itemId);
                } else if ("clear".equalsIgnoreCase(action)) {
                    cartService.clear(username);
                }
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
            }
        }

        req.setAttribute("cart", cartService.getCart(username));
        forward(req, resp, "cart.jsp");
    }

    private int parseInt(String s, int def) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return def;
        }
    }
}
