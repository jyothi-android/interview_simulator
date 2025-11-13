package com.ai.interview.simulator.interview_backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ai.interview.simulator.interview_backend.model.Result;
import com.ai.interview.simulator.interview_backend.repository.ResultRepository;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepository;

    public Result saveResult(Result result) {
        result.setCreatedAt(LocalDateTime.now());
        return resultRepository.save(result);
    }

    public List<Result> getResultsByUserId(Long userId) {
        return resultRepository.findByUserId(userId);
    }
}
