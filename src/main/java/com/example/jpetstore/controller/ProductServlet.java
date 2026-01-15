package com.example.jpetstore.controller;

import com.example.jpetstore.service.CatalogService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/product"})
public class ProductServlet extends BaseServlet {
    private final CatalogService catalogService = new CatalogService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        String id = req.getParameter("id");
        req.setAttribute("product", catalogService.getProduct(id));
        req.setAttribute("items", catalogService.listItemsByProduct(id));
        forward(req, resp, "product.jsp");
    }
}
