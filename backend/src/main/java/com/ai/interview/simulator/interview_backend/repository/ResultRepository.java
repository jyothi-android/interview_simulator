package com.ai.interview.simulator.interview_backend.repository;

import com.ai.interview.simulator.interview_backend.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByUserId(Long userId);
}
