package com.example.model;

import java.sql.Timestamp;

public class Result {
    private int id;
    private int quizId;
    private String userEmail;
    private int score;
    private int total;
    private Timestamp createdAt;

    public Result(int id, int quizId, String userEmail, int score, int total, Timestamp createdAt) {
        this.id = id;
        this.quizId = quizId;
        this.userEmail = userEmail;
        this.score = score;
        this.total = total;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public int getQuizId() { return quizId; }
    public String getUserEmail() { return userEmail; }
    public int getScore() { return score; }
    public int getTotal() { return total; }
    public Timestamp getCreatedAt() { return createdAt; }
}