package com.example.jpetstore.controller;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.entity.Order;
import com.example.jpetstore.service.OrderService;
import com.example.jpetstore.util.WebUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/order"})
public class OrderServlet extends BaseServlet {
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws java.io.IOException {
        Account user = WebUtil.currentUser(req);
        long id = parseLong(req.getParameter("id"), -1);
        if (id <= 0) {
            resp.sendRedirect(req.getContextPath() + "/orders");
            return;
        }

        Order o = orderService.getOrder(id);
        if (o == null || !user.getUsername().equals(o.getUsername())) {
            resp.sendRedirect(req.getContextPath() + "/orders");
            return;
        }

        req.setAttribute("order", o);
        forward(req, resp, "order.jsp");
    }

    private long parseLong(String s, long def) {
        try {
            return Long.parseLong(s);
        } catch (Exception e) {
            return def;
        }
    }
}
