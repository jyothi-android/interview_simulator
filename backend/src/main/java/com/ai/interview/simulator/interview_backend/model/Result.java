package com.ai.interview.simulator.interview_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String jobRole;
    private String experience;
    private String question;
    private String answer;
    private String feedback;
    private int score;
    private LocalDateTime createdAt = LocalDateTime.now();
}
