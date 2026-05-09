package com.example.servlet;

import com.example.dao.QuizDAO;
import com.example.model.Result;
import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    private QuizDAO quizDAO = new QuizDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("logged_in") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendRedirect(req.getContextPath() + "/quizzes");
            return;
        }
        
        int quizId = Integer.parseInt(idParam);
        String email = (String) session.getAttribute("user_email");
        
        Integer score = (Integer) session.getAttribute("quiz_" + quizId + "_score");
        Integer total = quizDAO.getQuizById(quizId).getQuestions().size();
        
        if (score == null) score = 0;

        if (session.getAttribute("quiz_" + quizId + "_saved") == null) {
            Result result = new Result(0, quizId, email, score, total, null);
            quizDAO.saveResult(result);
            session.setAttribute("quiz_" + quizId + "_saved", true);
            session.removeAttribute("quiz_" + quizId + "_index");
        }

        int percent = total > 0 ? (int) ((score / (double) total) * 100) : 0;
        String emoji = "🏆";
        if (percent < 50) {
            emoji = "💪";
        } else if (percent < 80) {
            emoji = "👍";
        }

        Map<String, Object> data = new HashMap<>();
        data.put("user_name", session.getAttribute("user_name"));
        data.put("score", score);
        data.put("total", total);
        data.put("percent", percent);
        data.put("emoji", emoji);

        Configuration cfg = (Configuration) getServletContext().getAttribute("freemarkerConfig");
        Template template = cfg.getTemplate("result.ftl");
        resp.setContentType("text/html;charset=UTF-8");
        try {
            template.process(data, resp.getWriter());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}