package com.languagelearning.services;

import com.languagelearning.models.Quiz;
import com.languagelearning.repositories.QuizRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class QuizService {
    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public Quiz create(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public Quiz findById(Long id) {
        return quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
    }

    public Page<Quiz> findByLanguageId(Long languageId, Pageable pageable) {
        return quizRepository.findByLanguageId(languageId, pageable);
    }

    public List<Quiz> findByLanguageId(Long languageId) {
        return quizRepository.findByLanguageId(languageId);
    }

    public Quiz update(Long id, Quiz quiz) {
        Quiz existing = findById(id);
        existing.setTitle(quiz.getTitle());
        existing.setDescription(quiz.getDescription());
        existing.setDifficulty(quiz.getDifficulty());
        return quizRepository.save(existing);
    }

    public void delete(Long id) {
        quizRepository.deleteById(id);
    }
}
