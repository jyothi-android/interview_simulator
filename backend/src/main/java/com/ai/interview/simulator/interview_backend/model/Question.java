package com.ai.interview.simulator.interview_backend.model;

public class Question {
    private String questionText;
    private String category;
    private String difficulty;

    // Constructors
    public Question() {}

    public Question(String questionText, String category, String difficulty) {
        this.questionText = questionText;
        this.category = category;
        this.difficulty = difficulty;
    }

    // Getters & Setters
    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
