package com.example.model;

public class Answer {
    private int id;
    private int questionId;
    private String text;
    private boolean isCorrect;

    public Answer(int id, int questionId, String text, boolean isCorrect) {
        this.id = id;
        this.questionId = questionId;
        this.text = text;
        this.isCorrect = isCorrect;
    }

    public int getId() { return id; }
    public int getQuestionId() { return questionId; }
    public String getText() { return text; }
    public boolean isCorrect() { return isCorrect; }
}