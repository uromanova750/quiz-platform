package com.example.servlet;

import com.example.dao.QuizDAO;
import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/quizzes")
public class QuizListServlet extends HttpServlet {

    private QuizDAO quizDAO = new QuizDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("logged_in") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String category = req.getParameter("category");
        String email = (String) session.getAttribute("user_email");

        // Лічильник пройдених сьогодні
        int completedToday = quizDAO.getCompletedTodayCount(email);

        // Мотиваційна фраза
        String motivation;
        if (completedToday == 0) {
            motivation = "Починай — перший крок найважливіший!";
        } else if (completedToday == 1) {
            motivation = "Чудовий початок! Продовжуй!";
        } else if (completedToday == 2) {
            motivation = "Два квізи — ти в ударі!";
        } else if (completedToday == 3) {
            motivation = "Три квізи! Знання ростуть!";
        } else if (completedToday == 4) {
            motivation = "Майже рекорд! Ще один?";
        } else {
            motivation = "5+ квізів! Ти справжній чемпіон!";
        }

        Map<String, Object> data = new HashMap<>();
        data.put("quizzes", quizDAO.getQuizzes(category));
        data.put("user_name", session.getAttribute("user_name"));
        data.put("current_category", category != null ? category : "");
        data.put("completed_today", completedToday);
        data.put("motivation", motivation);

        Configuration cfg = (Configuration) getServletContext()
            .getAttribute("freemarkerConfig");
        Template template = cfg.getTemplate("quizzes.ftl");
        resp.setContentType("text/html;charset=UTF-8");
        try {
            template.process(data, resp.getWriter());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
