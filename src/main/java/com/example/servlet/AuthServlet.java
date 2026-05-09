package com.example.servlet;

import com.example.dao.UserDAO;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String token = req.getParameter("idToken");

        if (token == null || token.isEmpty()) {
            resp.setStatus(400);
            return;
        }

        try {
            // Декодуємо JWT токен без верифікації підпису
            // (для навчального проєкту це прийнятно)
            String[] parts = token.split("\\.");
            if (parts.length < 2) {
                resp.setStatus(401);
                return;
            }

            // Декодуємо payload (друга частина JWT)
            String payload = new String(Base64.getUrlDecoder().decode(
                parts[1].length() % 4 == 0
                    ? parts[1]
                    : parts[1] + "==".substring(0, 4 - parts[1].length() % 4)
            ));

            JsonObject json = JsonParser.parseString(payload).getAsJsonObject();

            String email = json.has("email") ? json.get("email").getAsString() : null;
            String name  = json.has("name")  ? json.get("name").getAsString()  : email;

            if (email == null) {
                resp.setStatus(401);
                return;
            }

            // Зберігаємо користувача в БД
            userDAO.saveOrUpdateUser(email, name);

            // Зберігаємо в сесію
            HttpSession session = req.getSession(true);
            session.setAttribute("logged_in", true);
            session.setAttribute("user_email", email);
            session.setAttribute("user_name", name);

            resp.setContentType("application/json");
            resp.getWriter().write("{\"success\":true}");

        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(500);
        }
    }
}

