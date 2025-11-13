package com.ai.interview.simulator.interview_backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ai.interview.simulator.interview_backend.model.Result;
import com.ai.interview.simulator.interview_backend.service.ResultService;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "http://localhost:3000") // ✅ Allow frontend
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    // ✅ Save interview result
    @PostMapping("/save")
    public ResponseEntity<Result> saveResult(@RequestBody Result result) {
        Result saved = resultService.saveResult(result);
        return ResponseEntity.ok(saved);
    }

    // ✅ Fetch results for a specific user
    @GetMapping("/get/{userId}")
    public ResponseEntity<List<Result>> getResultsByUser(@PathVariable Long userId) {
        List<Result> results = resultService.getResultsByUserId(userId);
        return ResponseEntity.ok(results);
    }
}
