package com.ai.interview.simulator.interview_backend.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.interview.simulator.interview_backend.service.GeminiService;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "http://localhost:3000")
public class QuestionController {

    @Autowired
    private GeminiService geminiService;

    @PostMapping("/generate")
    public ResponseEntity<Map<String, Object>> generateQuestions(@RequestBody Map<String, String> request) {
        String role = request.get("role");
        String skills = request.get("skills");

        if (role == null || skills == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Missing 'role' or 'skills'"));
        }

        Map<String, Object> questions = geminiService.generateQuestions(role, skills);
        return ResponseEntity.ok(questions);
    }
}
