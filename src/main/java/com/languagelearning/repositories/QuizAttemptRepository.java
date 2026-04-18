package com.languagelearning.repositories;

import com.languagelearning.models.QuizAttempt;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {
    Page<QuizAttempt> findByUserId(Long userId, Pageable pageable);
    List<QuizAttempt> findByUserIdAndQuizId(Long userId, Long quizId);
    Long countByUserIdAndQuizId(Long userId, Long quizId);
}
