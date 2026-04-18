package com.languagelearning.repositories;

import com.languagelearning.models.Quiz;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Page<Quiz> findByLanguageId(Long languageId, Pageable pageable);
    List<Quiz> findByLanguageId(Long languageId);
}
