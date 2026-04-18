package com.languagelearning.services;

import com.languagelearning.models.Progress;
import com.languagelearning.repositories.ProgressRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ProgressService {
    private final ProgressRepository progressRepository;

    public ProgressService(ProgressRepository progressRepository) {
        this.progressRepository = progressRepository;
    }

    public Progress create(Progress progress) {
        return progressRepository.save(progress);
    }

    public Progress findById(Long id) {
        return progressRepository.findById(id).orElseThrow(() -> new RuntimeException("Progress not found"));
    }

    public Progress findByUserAndLanguage(Long userId, Long languageId) {
        return progressRepository.findByUserIdAndLanguageId(userId, languageId)
                .orElseThrow(() -> new RuntimeException("Progress not found"));
    }

    public List<Progress> findByUserId(Long userId) {
        return progressRepository.findByUserId(userId);
    }

    public List<Progress> findByLanguageId(Long languageId) {
        return progressRepository.findByLanguageId(languageId);
    }

    public Progress updateProgress(Long userId, Long languageId, Integer wordsLearned, 
                                   Integer lessonsCompleted, Float score) {
        Progress progress = progressRepository.findByUserIdAndLanguageId(userId, languageId)
                .orElseThrow(() -> new RuntimeException("Progress not found"));
        
        if (wordsLearned != null) progress.setWordsLearned(wordsLearned);
        if (lessonsCompleted != null) progress.setLessonsCompleted(lessonsCompleted);
        if (score != null) progress.setAverageScore(score);
        progress.setLastActivity(LocalDateTime.now());
        
        return progressRepository.save(progress);
    }
}
