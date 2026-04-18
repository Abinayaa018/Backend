package com.languagelearning.services;

import com.languagelearning.models.Vocabulary;
import com.languagelearning.repositories.VocabularyRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class VocabularyService {
    private final VocabularyRepository vocabularyRepository;

    public VocabularyService(VocabularyRepository vocabularyRepository) {
        this.vocabularyRepository = vocabularyRepository;
    }

    public Vocabulary create(Vocabulary vocabulary) {
        return vocabularyRepository.save(vocabulary);
    }

    public Vocabulary findById(Long id) {
        return vocabularyRepository.findById(id).orElseThrow(() -> new RuntimeException("Vocabulary not found"));
    }

    public Page<Vocabulary> findByLanguageId(Long languageId, Pageable pageable) {
        return vocabularyRepository.findByLanguageId(languageId, pageable);
    }

    public List<Vocabulary> findByLanguageAndCategory(Long languageId, String category) {
        return vocabularyRepository.findByLanguageIdAndCategory(languageId, category);
    }

    public Vocabulary update(Long id, Vocabulary vocabulary) {
        Vocabulary existing = findById(id);
        existing.setWord(vocabulary.getWord());
        existing.setTranslation(vocabulary.getTranslation());
        existing.setPronunciation(vocabulary.getPronunciation());
        existing.setCategory(vocabulary.getCategory());
        existing.setExample(vocabulary.getExample());
        existing.setDifficulty(vocabulary.getDifficulty());
        return vocabularyRepository.save(existing);
    }

    public void delete(Long id) {
        vocabularyRepository.deleteById(id);
    }
}
