package com.example.dao;

import com.example.model.Answer;
import com.example.model.Question;
import com.example.model.Quiz;
import com.example.model.Result;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizDAO {

    public List<Quiz> getQuizzes(String category) {
        List<Quiz> quizzes = new ArrayList<>();
        String sql = (category != null && !category.isEmpty())
            ? "SELECT * FROM quizzes WHERE category = ?"
            : "SELECT * FROM quizzes";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (category != null && !category.isEmpty()) {
                stmt.setString(1, category);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                quizzes.add(new Quiz(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("category")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quizzes;
    }

    public Quiz getQuizById(int id) {
        Quiz quiz = null;
        String sqlQuiz = "SELECT * FROM quizzes WHERE id = ?";
        String sqlQuestions = "SELECT * FROM questions WHERE quiz_id = ?";
        String sqlAnswers = "SELECT * FROM answers WHERE question_id = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmtQuiz = conn.prepareStatement(sqlQuiz)) {
            stmtQuiz.setInt(1, id);
            ResultSet rsQuiz = stmtQuiz.executeQuery();
            if (rsQuiz.next()) {
                quiz = new Quiz(id, rsQuiz.getString("title"), rsQuiz.getString("category"));
                try (PreparedStatement stmtQ = conn.prepareStatement(sqlQuestions)) {
                    stmtQ.setInt(1, id);
                    ResultSet rsQ = stmtQ.executeQuery();
                    List<Question> questions = new ArrayList<>();
                    while (rsQ.next()) {
                        Question q = new Question(
                            rsQ.getInt("id"), id, rsQ.getString("text"));
                        try (PreparedStatement stmtA = conn.prepareStatement(sqlAnswers)) {
                            stmtA.setInt(1, q.getId());
                            ResultSet rsA = stmtA.executeQuery();
                            List<Answer> answers = new ArrayList<>();
                            while (rsA.next()) {
                                answers.add(new Answer(
                                    rsA.getInt("id"), q.getId(),
                                    rsA.getString("text"),
                                    rsA.getBoolean("is_correct")));
                            }
                            q.setAnswers(answers);
                        }
                        questions.add(q);
                    }
                    quiz.setQuestions(questions);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quiz;
    }

    // Перевірити чи пройдено за останні 30 секунд
    public boolean hasRecentResult(int quizId, String email) {
        String sql = "SELECT * FROM results WHERE quiz_id = ? AND user_email = ? " +
                     "AND created_at > NOW() - INTERVAL 30 SECOND";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quizId);
            stmt.setString(2, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Скільки секунд залишилось до ресету
    public int getSecondsUntilReset(int quizId, String email) {
        String sql = "SELECT TIMESTAMPDIFF(SECOND, NOW(), " +
                     "DATE_ADD(created_at, INTERVAL 30 SECOND)) " +
                     "FROM results WHERE quiz_id = ? AND user_email = ? " +
                     "ORDER BY created_at DESC LIMIT 1";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quizId);
            stmt.setString(2, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Math.max(0, rs.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Скільки тестів пройдено сьогодні
    public int getCompletedTodayCount(String email) {
        String sql = "SELECT COUNT(*) FROM results WHERE user_email = ? " +
                     "AND DATE(created_at) = CURDATE()";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public void saveResult(Result result) {
        String sql = "INSERT INTO results (quiz_id, user_email, score, total) " +
                     "VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, result.getQuizId());
            stmt.setString(2, result.getUserEmail());
            stmt.setInt(3, result.getScore());
            stmt.setInt(4, result.getTotal());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
