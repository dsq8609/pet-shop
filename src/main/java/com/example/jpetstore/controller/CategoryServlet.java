package com.example.jpetstore.controller;

import com.example.jpetstore.service.CatalogService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/category"})
public class CategoryServlet extends BaseServlet {
    private final CatalogService catalogService = new CatalogService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        String id = req.getParameter("id");
        req.setAttribute("categoryId", id);
        req.setAttribute("products", catalogService.listProductsByCategory(id));
        forward(req, resp, "category.jsp");
    }
}
