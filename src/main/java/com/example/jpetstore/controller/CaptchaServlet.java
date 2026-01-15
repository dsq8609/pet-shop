package com.example.jpetstore.controller;

import javax.imageio.ImageIO;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

@WebServlet(urlPatterns = {"/captcha"})
public class CaptchaServlet extends HttpServlet {
    private static final String CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final Random R = new Random();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String key = req.getParameter("key");
        if (key == null || key.isBlank()) {
            key = "default";
        }

        int w = 110;
        int h = 38;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();

        g.setColor(new Color(245, 245, 245));
        g.fillRect(0, 0, w, h);

        for (int i = 0; i < 8; i++) {
            g.setColor(new Color(160 + R.nextInt(80), 160 + R.nextInt(80), 160 + R.nextInt(80)));
            int x1 = R.nextInt(w);
            int y1 = R.nextInt(h);
            int x2 = R.nextInt(w);
            int y2 = R.nextInt(h);
            g.drawLine(x1, y1, x2, y2);
        }

        String code = randomCode(4);
        req.getSession(true).setAttribute("captcha_" + key, code);

        g.setFont(new Font("Arial", Font.BOLD, 22));
        for (int i = 0; i < code.length(); i++) {
            g.setColor(new Color(40 + R.nextInt(120), 40 + R.nextInt(120), 40 + R.nextInt(120)));
            int x = 14 + i * 22;
            int y = 26 + R.nextInt(4);
            g.drawString(String.valueOf(code.charAt(i)), x, y);
        }

        g.dispose();

        resp.setContentType("image/png");
        resp.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        ImageIO.write(img, "png", resp.getOutputStream());
    }

    private String randomCode(int n) {
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append(CHARS.charAt(R.nextInt(CHARS.length())));
        }
        return sb.toString();
    }
}
