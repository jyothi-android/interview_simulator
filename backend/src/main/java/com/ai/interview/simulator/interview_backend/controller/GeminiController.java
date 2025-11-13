package com.ai.interview.simulator.interview_backend.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.interview.simulator.interview_backend.service.GeminiService;

@RestController
@RequestMapping("/api/gemini")
@CrossOrigin(origins = "http://localhost:3000")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/questions")
    public Map<String, Object> generateQuestions(@RequestBody Map<String, String> request) {
        String role = request.get("role");
        String skills = request.get("skills");

        if (role == null || skills == null) {
            return Map.of("error", "Missing fields: 'role' or 'skills'");
        }

        // ✅ Call correct method
        return geminiService.generateQuestions(role, skills);
    }
}
