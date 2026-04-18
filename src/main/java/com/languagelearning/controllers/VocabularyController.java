package com.languagelearning.controllers;

import com.languagelearning.dto.VocabularyDTO;
import com.languagelearning.models.Vocabulary;
import com.languagelearning.models.Language;
import com.languagelearning.services.VocabularyService;
import com.languagelearning.services.LanguageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/vocabulary")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:5173"})
public class VocabularyController {
    private final VocabularyService vocabularyService;
    private final LanguageService languageService;

    public VocabularyController(VocabularyService vocabularyService, LanguageService languageService) {
        this.vocabularyService = vocabularyService;
        this.languageService = languageService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody VocabularyDTO dto) {
        try {
            Language language = languageService.findById(dto.getLanguageId());
            Vocabulary vocabulary = Vocabulary.builder()
                    .language(language)
                    .word(dto.getWord())
                    .translation(dto.getTranslation())
                    .pronunciation(dto.getPronunciation())
                    .category(dto.getCategory())
                    .example(dto.getExample())
                    .difficulty(dto.getDifficulty())
                    .build();
            Vocabulary saved = vocabularyService.create(vocabulary);
            return ResponseEntity.ok(convertToDTO(saved));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            Vocabulary vocabulary = vocabularyService.findById(id);
            return ResponseEntity.ok(convertToDTO(vocabulary));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/language/{languageId}")
    public ResponseEntity<?> getByLanguage(@PathVariable Long languageId, 
                                          @RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "20") int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<Vocabulary> vocabularies = vocabularyService.findByLanguageId(languageId, pageable);
            return ResponseEntity.ok(vocabularies.map(this::convertToDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    @GetMapping("/category")
    public ResponseEntity<?> getByCategory(@RequestParam Long languageId, @RequestParam String category) {
        try {
            List<Vocabulary> vocabularies = vocabularyService.findByLanguageAndCategory(languageId, category);
            return ResponseEntity.ok(vocabularies.stream().map(this::convertToDTO).collect(Collectors.toList()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody VocabularyDTO dto) {
        try {
            Vocabulary vocabulary = Vocabulary.builder()
                    .word(dto.getWord())
                    .translation(dto.getTranslation())
                    .pronunciation(dto.getPronunciation())
                    .category(dto.getCategory())
                    .example(dto.getExample())
                    .difficulty(dto.getDifficulty())
                    .build();
            Vocabulary updated = vocabularyService.update(id, vocabulary);
            return ResponseEntity.ok(convertToDTO(updated));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            vocabularyService.delete(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    private VocabularyDTO convertToDTO(Vocabulary vocabulary) {
        return VocabularyDTO.builder()
                .id(vocabulary.getId())
                .languageId(vocabulary.getLanguage().getId())
                .word(vocabulary.getWord())
                .translation(vocabulary.getTranslation())
                .pronunciation(vocabulary.getPronunciation())
                .category(vocabulary.getCategory())
                .example(vocabulary.getExample())
                .difficulty(vocabulary.getDifficulty())
                .build();
    }
}
