package com.example.model;

import java.util.List;

public class Question {
    private int id;
    private int quizId;
    private String text;
    private List<Answer> answers;

    public Question(int id, int quizId, String text) {
        this.id = id;
        this.quizId = quizId;
        this.text = text;
    }

    public int getId() { return id; }
    public int getQuizId() { return quizId; }
    public String getText() { return text; }
    public List<Answer> getAnswers() { return answers; }
    public void setAnswers(List<Answer> answers) { this.answers = answers; }
}