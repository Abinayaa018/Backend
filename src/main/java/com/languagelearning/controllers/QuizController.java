package com.languagelearning.controllers;

import com.languagelearning.dto.QuizDTO;
import com.languagelearning.models.Quiz;
import com.languagelearning.models.Language;
import com.languagelearning.services.QuizService;
import com.languagelearning.services.LanguageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/quiz")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:5173"})
public class QuizController {
    private final QuizService quizService;
    private final LanguageService languageService;

    public QuizController(QuizService quizService, LanguageService languageService) {
        this.quizService = quizService;
        this.languageService = languageService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody QuizDTO dto) {
        try {
            Language language = languageService.findById(dto.getLanguageId());
            Quiz quiz = Quiz.builder()
                    .language(language)
                    .title(dto.getTitle())
                    .description(dto.getDescription())
                    .difficulty(dto.getDifficulty())
                    .build();
            Quiz saved = quizService.create(quiz);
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
            Quiz quiz = quizService.findById(id);
            return ResponseEntity.ok(convertToDTO(quiz));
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
            Page<Quiz> quizzes = quizService.findByLanguageId(languageId, pageable);
            return ResponseEntity.ok(quizzes.map(this::convertToDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody QuizDTO dto) {
        try {
            Quiz quiz = Quiz.builder()
                    .title(dto.getTitle())
                    .description(dto.getDescription())
                    .difficulty(dto.getDifficulty())
                    .build();
            Quiz updated = quizService.update(id, quiz);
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
            quizService.delete(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    private QuizDTO convertToDTO(Quiz quiz) {
        return QuizDTO.builder()
                .id(quiz.getId())
                .languageId(quiz.getLanguage().getId())
                .title(quiz.getTitle())
                .description(quiz.getDescription())
                .difficulty(quiz.getDifficulty())
                .build();
    }
}
