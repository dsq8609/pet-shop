package com.example.jpetstore.controller;

import com.example.jpetstore.service.CatalogService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/search"})
public class SearchServlet extends BaseServlet {
    private final CatalogService catalogService = new CatalogService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        String q = req.getParameter("q");
        if (q == null) {
            q = "";
        }
        CatalogService.SearchResult r = catalogService.search(q);
        req.setAttribute("products", r.getProducts());
        req.setAttribute("items", r.getItems());
        forward(req, resp, "search.jsp");
    }
}
