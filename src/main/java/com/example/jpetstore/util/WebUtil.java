package com.example.jpetstore.util;

import com.example.jpetstore.entity.Account;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public final class WebUtil {
    private WebUtil() {
    }

    public static Account currentUser(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session == null) {
            return null;
        }
        Object u = session.getAttribute("user");
        if (u instanceof Account) {
            return (Account) u;
        }
        return null;
    }
}
