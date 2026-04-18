package com.languagelearning.services;

import com.languagelearning.models.Language;
import com.languagelearning.repositories.LanguageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LanguageService {
    private final LanguageRepository languageRepository;

    public LanguageService(LanguageRepository languageRepository) {
        this.languageRepository = languageRepository;
    }

    public Language create(Language language) {
        return languageRepository.save(language);
    }

    public Language findById(Long id) {
        return languageRepository.findById(id).orElseThrow(() -> new RuntimeException("Language not found"));
    }

    public List<Language> findAll() {
        return languageRepository.findAll();
    }

    public Language update(Long id, Language language) {
        Language existing = findById(id);
        existing.setName(language.getName());
        existing.setCode(language.getCode());
        existing.setFlag(language.getFlag());
        existing.setDescription(language.getDescription());
        return languageRepository.save(existing);
    }

    public void delete(Long id) {
        languageRepository.deleteById(id);
    }
}
