package com.example.jpetstore.controller;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.service.AccountService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends BaseServlet {
    private final AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        try {
            resp.sendRedirect(req.getContextPath() + "/auth?tab=login");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws java.io.IOException {
        String username = trim(req.getParameter("username"));
        String password = trim(req.getParameter("password"));
        String captcha = trim(req.getParameter("captcha"));
        String from = trim(req.getParameter("from"));

        String expected = (String) req.getSession(true).getAttribute("captcha_login");
        if (expected == null || captcha == null || !expected.equalsIgnoreCase(captcha)) {
            if ("auth".equals(from)) {
                req.getSession(true).setAttribute("errorLogin", "验证码错误");
                resp.sendRedirect(req.getContextPath() + "/auth?tab=login");
            } else {
                req.setAttribute("error", "验证码错误");
                forward(req, resp, "login.jsp");
            }
            return;
        }

        Account a = accountService.authenticate(username, password);
        if (a == null) {
            if ("auth".equals(from)) {
                req.getSession(true).setAttribute("errorLogin", "用户名或密码错误");
                resp.sendRedirect(req.getContextPath() + "/auth?tab=login");
            } else {
                req.setAttribute("error", "用户名或密码错误");
                forward(req, resp, "login.jsp");
            }
            return;
        }

        req.getSession(true).setAttribute("user", a);
        resp.sendRedirect(req.getContextPath() + "/index");
    }

    private String trim(String s) {
        if (s == null) {
            return null;
        }
        s = s.trim();
        return s.isEmpty() ? null : s;
    }
}
