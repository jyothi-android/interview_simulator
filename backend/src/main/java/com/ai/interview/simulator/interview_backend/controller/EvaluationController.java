package com.ai.interview.simulator.interview_backend.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.interview.simulator.interview_backend.model.Result;
import com.ai.interview.simulator.interview_backend.service.GeminiService;
import com.ai.interview.simulator.interview_backend.service.ResultService;

@RestController
@RequestMapping("/api/evaluate")
@CrossOrigin(origins = "http://localhost:3000")
public class EvaluationController {

    @Autowired
    private GeminiService geminiService;

    @Autowired
    private ResultService resultService;

    @PostMapping
    public ResponseEntity<Map<String, String>> evaluateAnswer(@RequestBody Map<String, String> payload) {
        String question = payload.get("question");
        String answer = payload.get("answer");

        if (question == null || answer == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Missing question or answer"));
        }

        // Changed Map<String, String> to Map<String, Object>
        Map<String, String> eval = geminiService.evaluateAnswer(question, answer);

        // Handle flexible response safely
        String feedback = "";
        if (eval.get("evaluation") != null) {
            feedback = eval.get("evaluation").toString();
        } else if (eval.get("feedback") != null) {
            feedback = eval.get("feedback").toString();
        } else {
            feedback = "No feedback.";
        }

        Result result = new Result();
        result.setUserId(1L);
        result.setQuestion(question);
        result.setAnswer(answer);
        result.setFeedback(feedback);
        result.setScore(0);
        result.setCreatedAt(LocalDateTime.now());

        resultService.saveResult(result);

        return ResponseEntity.ok(eval);
    }
}
