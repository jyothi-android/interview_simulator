package com.ai.interview.simulator.interview_backend.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

@Service
public class GeminiService {

    @Value("${GEMINI_API_KEY}")
    private String apiKey;

    // ✅ Gemini 2.0 Flash works ONLY on v1beta for generateContent
    private static final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=";

    public Map<String, String> evaluateAnswer(String question, String answer) {
        int score;
        String feedback;

        if (answer == null || answer.trim().isEmpty()) {
            score = 0;
            feedback = "No answer provided.";
        } else if (answer.length() > 150) {
            score = 10;
            feedback = "Excellent, very detailed answer.";
        } else if (answer.length() > 80) {
            score = 8;
            feedback = "Good answer with sufficient detail.";
        } else if (answer.length() > 40) {
            score = 6;
            feedback = "Average answer; could be improved.";
        } else {
            score = 4;
            feedback = "Too short; needs more detail.";
        }

        Map<String, String> result = new HashMap<>();
        result.put("question", question);
        result.put("answer", answer);
        result.put("score", String.valueOf(score));
        result.put("feedback", feedback);

        return result;
    }

    // ✅ Generate Interview Questions
    public Map<String, Object> generateQuestions(String role, String skills) {

    String prompt = String.format(
        "Generate exactly 5 technical interview questions for a %s role. " +
        "Focus on skills: %s. " +
        "Return the questions strictly as a JSON array. Example: [\"Q1\", \"Q2\", \"Q3\"]",
        role, skills
    );

    OkHttpClient client = new OkHttpClient();
    ObjectMapper mapper = new ObjectMapper();

    try {

        // ✅ BASIC BODY — the only one guaranteed to work
        Map<String, Object> body = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(
                    Map.of("text", prompt)
                ))
            )
        );

        String requestJson = mapper.writeValueAsString(body);

        Request request = new Request.Builder()
                .url(GEMINI_URL + apiKey)
                .post(RequestBody.create(requestJson, MediaType.parse("application/json")))
                .build();

        try (Response response = client.newCall(request).execute()) {

            String responseBody = response.body().string();
            System.out.println("Gemini raw response:\n" + responseBody);

            if (!response.isSuccessful()) {
                return Map.of("error", "Gemini API request failed: " + response.code() + " → " + response.message());
            }

            JsonNode root = mapper.readTree(responseBody);
            String text = root.path("candidates").get(0)
                    .path("content").path("parts").get(0)
                    .path("text").asText();

            // ✅ Remove code fences if present
            String cleaned = text
                .replace("```json", "")
                .replace("```", "")
                .trim();

            // ✅ Parse JSON array
            List<String> questions = mapper.readValue(cleaned, List.class);

            return Map.of("questions", questions);
        }

    } catch (Exception e) {
        e.printStackTrace();
        return Map.of("error", "Exception: " + e.getMessage());
    }
}

}
