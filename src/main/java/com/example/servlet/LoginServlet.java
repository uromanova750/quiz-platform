package com.example.servlet;

import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {"/login", ""})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("logged_in") != null) {
            resp.sendRedirect(req.getContextPath() + "/quizzes");
            return;
        }

        Configuration cfg = (Configuration) getServletContext().getAttribute("freemarkerConfig");
        Template template = cfg.getTemplate("login.ftl");
        resp.setContentType("text/html;charset=UTF-8");
        try {
            template.process(null, resp.getWriter());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}