package com.ai.interview.simulator.interview_backend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/answers")
@CrossOrigin(origins = "http://localhost:3000")
public class AnswerController {

    @PostMapping("/submit")
    public Map<String, String> saveAnswer(@RequestBody Map<String, Object> payload) {
        String questionText = (String) payload.get("questionText");
        String answerText = (String) payload.get("answerText");
        String topic = (String) payload.get("topic");
        Integer userId = (Integer) payload.get("userId");

        // For now, mock save confirmation
        return Map.of(
            "message", "Answer saved successfully!",
            "question", questionText,
            "answer", answerText,
            "topic", topic,
            "userId", String.valueOf(userId)
        );
    }
}
