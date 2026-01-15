package com.example.jpetstore.controller;

import com.example.jpetstore.service.AccountService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/api/account/username-exists"})
public class UsernameAvailabilityServlet extends BaseServlet {
    private final AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String username = trim(req.getParameter("username"));
        String exclude = trim(req.getParameter("exclude"));
        boolean exists = accountService.usernameExists(username, exclude);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().print("{\"exists\":" + exists + "}");
    }

    private String trim(String value) {
        if (value == null) {
            return null;
        }
        value = value.trim();
        return value.isEmpty() ? null : value;
    }
}
