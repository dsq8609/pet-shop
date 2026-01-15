package com.example.jpetstore.controller;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.service.AccountService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/register"})
public class RegisterServlet extends BaseServlet {
    private final AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        try {
            resp.sendRedirect(req.getContextPath() + "/auth?tab=register");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws java.io.IOException {
        String username = trim(req.getParameter("username"));
        String password = trim(req.getParameter("password"));
        String email = trim(req.getParameter("email"));
        String phone = trim(req.getParameter("phone"));
        String address1 = trim(req.getParameter("address1"));
        String address2 = trim(req.getParameter("address2"));
        String captcha = trim(req.getParameter("captcha"));
        String from = trim(req.getParameter("from"));

        String expected = (String) req.getSession(true).getAttribute("captcha_register");
        if (expected == null || captcha == null || !expected.equalsIgnoreCase(captcha)) {
            if ("auth".equals(from)) {
                req.getSession(true).setAttribute("errorRegister", "验证码错误");
                resp.sendRedirect(req.getContextPath() + "/auth?tab=register");
            } else {
                req.setAttribute("error", "验证码错误");
                forward(req, resp, "register.jsp");
            }
            return;
        }

        Account a = new Account();
        a.setUsername(username);
        a.setEmail(email);
        a.setPhone(phone);
        a.setAddress1(address1);
        a.setAddress2(address2);

        try {
            accountService.register(a, password);
        } catch (Exception e) {
            String msg = e.getMessage();
            if (msg == null || msg.isBlank()) {
                msg = "注册失败";
            }

            if ("auth".equals(from)) {
                req.getSession(true).setAttribute("errorRegister", msg);
                resp.sendRedirect(req.getContextPath() + "/auth?tab=register");
            } else {
                req.setAttribute("error", msg);
                forward(req, resp, "register.jsp");
            }
            return;
        }

        req.getSession(true).setAttribute("user", accountService.getByUsername(username));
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
