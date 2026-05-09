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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("logged_in") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String category = req.getParameter("category");
        Map<String, Object> data = new HashMap<>();
        data.put("quizzes", quizDAO.getQuizzes(category));
        data.put("user_name", session.getAttribute("user_name"));
        data.put("current_category", category != null ? category : "");

        Configuration cfg = (Configuration) getServletContext().getAttribute("freemarkerConfig");
        Template template = cfg.getTemplate("quizzes.ftl");
        resp.setContentType("text/html;charset=UTF-8");
        try {
            template.process(data, resp.getWriter());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}