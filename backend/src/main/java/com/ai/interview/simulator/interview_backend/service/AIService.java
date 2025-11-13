// package com.ai.interview.simulator.interview_backend.service;

// import java.time.Duration;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.stereotype.Service;

// import com.fasterxml.jackson.core.type.TypeReference;
// import com.fasterxml.jackson.databind.ObjectMapper;
// import com.theokanning.openai.completion.chat.ChatCompletionRequest;
// import com.theokanning.openai.completion.chat.ChatMessage;
// import com.theokanning.openai.service.OpenAiService;

// @Service
// public class AIService {

//     private final OpenAiService openAiService;
//     private final ObjectMapper objectMapper = new ObjectMapper();

//     public AIService(@Value("${openai.api.key}") String apiKey) {
//         this.openAiService = new OpenAiService(apiKey, Duration.ofSeconds(60));
//     }

//     // ✅ Generate questions with (role, skills)
//     public Map<String, Object> generateQuestions(String role, String skills) {
//         Map<String, Object> result = new HashMap<>();
//         try {
//             String prompt = String.format(
//                     "Generate 5 detailed technical interview questions for a '%s' role focusing on %s. "
//                             + "Respond strictly in valid JSON array format like: "
//                             + "[{\"question\": \"...\", \"answer\": \"...\"}].",
//                     role, skills);

//             ChatCompletionRequest request = ChatCompletionRequest.builder()
//                     .model("gpt-3.5-turbo")
//                     .messages(List.of(new ChatMessage("user", prompt)))
//                     .maxTokens(800)
//                     .temperature(0.7)
//                     .build();

//             var response = openAiService.createChatCompletion(request);
//             String content = response.getChoices().get(0).getMessage().getContent();

//             // Try to parse JSON properly
//             List<Map<String, String>> questionList = objectMapper.readValue(content, new TypeReference<>() {});
//             result.put("questions", questionList);

//         } catch (Exception e) {
//             e.printStackTrace();
//             result.put("error", "Error generating questions: " + e.getMessage());
//         }
//         return result;
//     }

//     // ✅ Evaluate answers with structured JSON response
//     public Map<String, Object> evaluateAnswer(String question, String answer) {
//         Map<String, Object> result = new HashMap<>();
//         try {
//             String prompt = "Evaluate the following answer for correctness and depth. "
//                     + "Question: " + question + " Answer: " + answer
//                     + ". Respond strictly in JSON: {\"score\": 8, \"feedback\": \"...\"}.";

//             ChatCompletionRequest request = ChatCompletionRequest.builder()
//                     .model("gpt-3.5-turbo")
//                     .messages(List.of(new ChatMessage("user", prompt)))
//                     .maxTokens(200)
//                     .temperature(0.6)
//                     .build();

//             var response = openAiService.createChatCompletion(request);
//             String content = response.getChoices().get(0).getMessage().getContent();

//             // Parse JSON
//             Map<String, Object> evaluation = objectMapper.readValue(content, new TypeReference<>() {});
//             result.putAll(evaluation);

//         } catch (Exception e) {
//             e.printStackTrace();
//             result.put("error", "Error evaluating answer: " + e.getMessage());
//         }
//         return result;
//     }
// }
