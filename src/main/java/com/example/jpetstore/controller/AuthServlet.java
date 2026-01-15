package com.example.jpetstore.controller;

import com.example.jpetstore.util.WebUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/auth"})
public class AuthServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (WebUtil.currentUser(req) != null) {
            resp.sendRedirect(req.getContextPath() + "/index");
            return;
        }

        String tab = req.getParameter("tab");
        if (tab == null || tab.isBlank()) {
            tab = "login";
        }
        req.setAttribute("tab", tab);

        Object errorLogin = req.getSession(true).getAttribute("errorLogin");
        if (errorLogin != null) {
            req.setAttribute("errorLogin", errorLogin);
            req.getSession(true).removeAttribute("errorLogin");
        }
        Object errorRegister = req.getSession(true).getAttribute("errorRegister");
        if (errorRegister != null) {
            req.setAttribute("errorRegister", errorRegister);
            req.getSession(true).removeAttribute("errorRegister");
        }

        forward(req, resp, "auth.jsp");
    }
}
