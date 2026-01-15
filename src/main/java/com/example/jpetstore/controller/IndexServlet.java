package com.example.jpetstore.controller;

import com.example.jpetstore.service.CatalogService;
import com.example.jpetstore.util.WebUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;

@WebServlet(urlPatterns = {"/index"})
public class IndexServlet extends BaseServlet {
    private final CatalogService catalogService = new CatalogService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (WebUtil.currentUser(req) == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }
        req.setAttribute("categories", catalogService.listCategories());
        req.setAttribute("heroSlides", Arrays.asList(
                "20260115100251_329_5.png",
                "20260115100321_330_5.png",
                "20260115100343_331_5.png"
        ));
        forward(req, resp, "index.jsp");
    }
}
