package com.ai.interview.simulator.interview_backend.repository;

import com.ai.interview.simulator.interview_backend.model.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByUserId(Long userId);
}
