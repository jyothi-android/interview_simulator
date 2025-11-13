package com.ai.interview.simulator.interview_backend.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.interview.simulator.interview_backend.service.GeminiService;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:3000")
public class AIController {

    private final GeminiService geminiService;

    public AIController(GeminiService aiService) {
        this.geminiService = aiService;
    }

    @PostMapping("/generate-questions")
    public Map<String, Object> generateQuestions(@RequestBody Map<String, String> request) {
        String role = request.get("role");
        String skills = request.get("skills");
        return geminiService.generateQuestions(role, skills);
    }

    @PostMapping("/evaluate-answer")
    public Map<String, String> evaluateAnswer(@RequestBody Map<String, String> request) {
        String question = request.get("question");
        String answer = request.get("answer");
        return geminiService.evaluateAnswer(question, answer);
    }
}
