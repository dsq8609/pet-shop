package com.example.jpetstore.controller;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public abstract class BaseServlet extends HttpServlet {
    protected void forward(HttpServletRequest req, HttpServletResponse resp, String jsp) {
        try {
            req.getRequestDispatcher("/WEB-INF/jsp/" + jsp).forward(req, resp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
