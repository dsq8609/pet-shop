package com.example.jpetstore.controller;

import com.example.jpetstore.entity.Account;
import com.example.jpetstore.service.AccountService;
import com.example.jpetstore.util.WebUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/account"})
public class AccountServlet extends BaseServlet {
    private final AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        Account user = WebUtil.currentUser(req);
        String error = (String) req.getSession(true).getAttribute("errorAccount");
        if (error != null) {
            req.getSession(true).removeAttribute("errorAccount");
        }
        req.setAttribute("error", error);
        req.setAttribute("account", accountService.getByUsername(user.getUsername()));
        forward(req, resp, "account.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws java.io.IOException {
        Account user = WebUtil.currentUser(req);
        Account a = new Account();
        a.setUsername(user.getUsername());
        String newUsername = trim(req.getParameter("username"));
        try {
            if (newUsername == null || newUsername.isBlank()) {
                throw new IllegalArgumentException("用户名不能为空");
            }
            if (!newUsername.equalsIgnoreCase(user.getUsername())) {
                accountService.changeUsername(user.getUsername(), newUsername);
            }
            a.setUsername(newUsername);
            a.setEmail(trim(req.getParameter("email")));
            a.setPhone(trim(req.getParameter("phone")));
            a.setAddress1(trim(req.getParameter("address1")));
            a.setAddress2(trim(req.getParameter("address2")));

            accountService.updateProfile(a);
            req.getSession(true).setAttribute("user", accountService.getByUsername(newUsername));
            resp.sendRedirect(req.getContextPath() + "/account");
        } catch (Exception e) {
            String msg = e.getMessage();
            if (msg == null || msg.isBlank()) {
                msg = "保存失败";
            }
            req.getSession(true).setAttribute("errorAccount", msg);
            resp.sendRedirect(req.getContextPath() + "/account");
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
