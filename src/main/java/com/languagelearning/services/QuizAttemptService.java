package com.languagelearning.services;

import com.languagelearning.models.QuizAttempt;
import com.languagelearning.repositories.QuizAttemptRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class QuizAttemptService {
    private final QuizAttemptRepository quizAttemptRepository;

    public QuizAttemptService(QuizAttemptRepository quizAttemptRepository) {
        this.quizAttemptRepository = quizAttemptRepository;
    }

    public QuizAttempt create(QuizAttempt quizAttempt) {
        return quizAttemptRepository.save(quizAttempt);
    }

    public QuizAttempt findById(Long id) {
        return quizAttemptRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz attempt not found"));
    }

    public Page<QuizAttempt> findByUserId(Long userId, Pageable pageable) {
        return quizAttemptRepository.findByUserId(userId, pageable);
    }

    public List<QuizAttempt> findByUserAndQuizId(Long userId, Long quizId) {
        return quizAttemptRepository.findByUserIdAndQuizId(userId, quizId);
    }

    public Long countUserAttempts(Long userId, Long quizId) {
        return quizAttemptRepository.countByUserIdAndQuizId(userId, quizId);
    }
}
