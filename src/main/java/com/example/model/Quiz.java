package com.example.model;

import java.util.List;

public class Quiz {
    private int id;
    private String title;
    private String category;
    private List<Question> questions;

    public Quiz(int id, String title, String category) {
        this.id = id;
        this.title = title;
        this.category = category;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}