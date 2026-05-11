package com.example.servlet;

import com.example.dao.QuizDAO;
import com.example.model.Quiz;
import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {

    private QuizDAO quizDAO = new QuizDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("logged_in") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String quizIdStr = req.getParameter("id");
        if (quizIdStr == null) {
            resp.sendRedirect(req.getContextPath() + "/quizzes");
            return;
        }

        int quizId = Integer.parseInt(quizIdStr);
        String email = (String) session.getAttribute("user_email");
        String restart = req.getParameter("restart");

        if (restart != null || session.getAttribute("quiz_" + quizId + "_index") == null) {
            if (quizDAO.hasRecentResult(quizId, email)) {
                int secondsLeft = quizDAO.getSecondsUntilReset(quizId, email);

                Map<String, Object> data = new HashMap<>();
                data.put("user_name", session.getAttribute("user_name"));
                data.put("seconds_left", secondsLeft);
                data.put("quiz_id", quizId);

                Configuration cfg = (Configuration) getServletContext()
                    .getAttribute("freemarkerConfig");
                Template template = cfg.getTemplate("cooldown.ftl");
                resp.setContentType("text/html;charset=UTF-8");
                try {
                    template.process(data, resp.getWriter());
                } catch (Exception e) {
                    throw new ServletException(e);
                }
                return;
            }
            session.setAttribute("quiz_" + quizId + "_index", 0);
            session.setAttribute("quiz_" + quizId + "_score", 0);
            session.removeAttribute("quiz_" + quizId + "_saved");
        }

        Quiz quiz = quizDAO.getQuizById(quizId);
        if (quiz == null || quiz.getQuestions() == null || quiz.getQuestions().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/quizzes");
            return;
        }

        int currentIndex = (Integer) session.getAttribute("quiz_" + quizId + "_index");
        if (currentIndex >= quiz.getQuestions().size()) {
            resp.sendRedirect(req.getContextPath() + "/result?id=" + quizId);
            return;
        }

        Map<String, Object> data = new HashMap<>();
        data.put("user_name", session.getAttribute("user_name"));
        data.put("quiz", quiz);
        data.put("question", quiz.getQuestions().get(currentIndex));
        data.put("currentIndex", currentIndex);
        data.put("totalQuestions", quiz.getQuestions().size());
        data.put("progress", (int) ((currentIndex / (double) quiz.getQuestions().size()) * 100));

        Configuration cfg = (Configuration) getServletContext()
            .getAttribute("freemarkerConfig");
        Template template = cfg.getTemplate("quiz.ftl");
        resp.setContentType("text/html;charset=UTF-8");
        try {
            template.process(data, resp.getWriter());
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("logged_in") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int quizId = Integer.parseInt(req.getParameter("quizId"));
        int answerId = -1;
        if (req.getParameter("answerId") != null) {
            answerId = Integer.parseInt(req.getParameter("answerId"));
        }

        Quiz quiz = quizDAO.getQuizById(quizId);
        int currentIndex = (Integer) session.getAttribute("quiz_" + quizId + "_index");
        final int finalAnswerId = answerId;

        boolean isCorrect = quiz.getQuestions().get(currentIndex).getAnswers()
            .stream().anyMatch(a -> a.getId() == finalAnswerId && a.isCorrect());

        if (isCorrect) {
            int score = (Integer) session.getAttribute("quiz_" + quizId + "_score");
            session.setAttribute("quiz_" + quizId + "_score", score + 1);
        }

        session.setAttribute("quiz_" + quizId + "_index", currentIndex + 1);
        resp.sendRedirect(req.getContextPath() + "/quiz?id=" + quizId);
    }
}
