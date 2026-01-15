package com.example.jpetstore.controller;

import com.example.jpetstore.service.CatalogService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/api/products/autocomplete"})
public class ProductAutocompleteServlet extends BaseServlet {
    private final CatalogService catalogService = new CatalogService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String query = trim(req.getParameter("q"));
        int limit = 6;
        String limitParam = trim(req.getParameter("limit"));
        if (limitParam != null) {
            try {
                limit = Integer.parseInt(limitParam);
            } catch (NumberFormatException ignored) {
            }
        }
        List<String> names = catalogService.autocompleteProductNames(query, limit);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        StringBuilder payload = new StringBuilder();
        payload.append("[");
        for (int i = 0; i < names.size(); i++) {
            if (i > 0) {
                payload.append(",");
            }
            payload.append("\"").append(escapeJson(names.get(i))).append("\"");
        }
        payload.append("]");
        resp.getWriter().write(payload.toString());
    }

    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\"", "\\\"").replace("\\", "\\\\");
    }

    private String trim(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
