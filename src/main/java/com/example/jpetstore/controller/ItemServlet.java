package com.example.jpetstore.controller;

import com.example.jpetstore.service.CatalogService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/item"})
public class ItemServlet extends BaseServlet {
    private final CatalogService catalogService = new CatalogService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        String id = req.getParameter("id");
        req.setAttribute("item", catalogService.getItem(id));
        forward(req, resp, "item.jsp");
    }
}
