package com.example.jpetstore.filter;

import com.example.jpetstore.dao.UserLogDao;
import com.example.jpetstore.entity.Account;
import com.example.jpetstore.util.WebUtil;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebFilter(urlPatterns = "/*")
public class LogFilter implements Filter {
    private final UserLogDao userLogDao = new UserLogDao();

    @Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;

        String uri = req.getRequestURI();
        if (uri.contains("/static/") || uri.endsWith(".css") || uri.endsWith(".js") || uri.endsWith(".png") || uri.endsWith(".jpg") || uri.endsWith(".gif")) {
            chain.doFilter(request, response);
            return;
        }

        chain.doFilter(request, response);

        String ctx = req.getContextPath();
        String path = uri.startsWith(ctx) ? uri.substring(ctx.length()) : uri;

        String action = null;
        String targetType = null;
        String targetId = null;

        if (path.startsWith("/item")) {
            action = "VIEW_ITEM";
            targetType = "ITEM";
            targetId = req.getParameter("id");
        } else if (path.startsWith("/product")) {
            action = "VIEW_PRODUCT";
            targetType = "PRODUCT";
            targetId = req.getParameter("id");
        } else if (path.startsWith("/category")) {
            action = "VIEW_CATEGORY";
            targetType = "CATEGORY";
            targetId = req.getParameter("id");
        } else if (path.startsWith("/search")) {
            action = "SEARCH";
            targetType = "QUERY";
            targetId = req.getParameter("q");
        } else if (path.startsWith("/cart")) {
            String a = req.getParameter("action");
            if (a == null) {
                action = "VIEW_CART";
            } else if ("add".equalsIgnoreCase(a)) {
                action = "ADD_TO_CART";
                targetType = "ITEM";
                targetId = req.getParameter("itemId");
            } else if ("update".equalsIgnoreCase(a)) {
                action = "UPDATE_CART";
                targetType = "ITEM";
                targetId = req.getParameter("itemId");
            } else if ("remove".equalsIgnoreCase(a)) {
                action = "REMOVE_FROM_CART";
                targetType = "ITEM";
                targetId = req.getParameter("itemId");
            }
        } else if (path.startsWith("/checkout")) {
            action = "CHECKOUT";
        } else if (path.startsWith("/orders")) {
            action = "VIEW_ORDERS";
        } else if (path.startsWith("/order")) {
            action = "VIEW_ORDER";
            targetType = "ORDER";
            targetId = req.getParameter("id");
        } else if (path.startsWith("/login")) {
            if ("POST".equalsIgnoreCase(req.getMethod())) {
                action = "LOGIN";
            }
        } else if (path.startsWith("/logout")) {
            action = "LOGOUT";
        } else if (path.startsWith("/register")) {
            if ("POST".equalsIgnoreCase(req.getMethod())) {
                action = "REGISTER";
            }
        }

        if (action == null) {
            return;
        }

        Account u = WebUtil.currentUser(req);
        String username = u == null ? null : u.getUsername();
        String ip = req.getRemoteAddr();
        String userAgent = req.getHeader("User-Agent");

        try {
            userLogDao.insert(username, action, targetType, targetId, path, req.getMethod(), ip, userAgent);
        } catch (Exception ignored) {
        }
    }

    @Override
    public void destroy() {
    }
}
