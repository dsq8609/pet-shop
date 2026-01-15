package com.example.jpetstore.controller;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.service.OrderService;
import com.example.jpetstore.util.WebUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/orders"})
public class OrdersServlet extends BaseServlet {
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        Account user = WebUtil.currentUser(req);
        req.setAttribute("orders", orderService.listOrders(user.getUsername()));
        forward(req, resp, "orders.jsp");
    }
}
