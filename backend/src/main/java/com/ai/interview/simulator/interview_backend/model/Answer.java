package com.ai.interview.simulator.interview_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "answers")
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; // optional: map to User later
    @Column(columnDefinition = "TEXT")
    private String questionText;

    @Column(columnDefinition = "LONGTEXT")
    private String answerText;

    private String topic;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Answer() {}

    public Answer(Long userId, String questionText, String answerText, String topic) {
        this.userId = userId;
        this.questionText = questionText;
        this.answerText = answerText;
        this.topic = topic;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }

    public String getAnswerText() { return answerText; }
    public void setAnswerText(String answerText) { this.answerText = answerText; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}