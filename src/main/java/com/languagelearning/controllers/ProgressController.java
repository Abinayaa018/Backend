package com.languagelearning.controllers;

import com.languagelearning.dto.ProgressDTO;
import com.languagelearning.models.Progress;
import com.languagelearning.models.User;
import com.languagelearning.models.Language;
import com.languagelearning.services.ProgressService;
import com.languagelearning.services.UserService;
import com.languagelearning.services.LanguageService;
import com.languagelearning.security.JwtTokenProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:5173"})
public class ProgressController {
    private final ProgressService progressService;
    private final UserService userService;
    private final LanguageService languageService;
    private final JwtTokenProvider jwtTokenProvider;

    public ProgressController(ProgressService progressService, UserService userService, 
                             LanguageService languageService, JwtTokenProvider jwtTokenProvider) {
        this.progressService = progressService;
        this.userService = userService;
        this.languageService = languageService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestHeader("Authorization") String token, @RequestBody ProgressDTO dto) {
        try {
            Long userId = jwtTokenProvider.getUserIdFromToken(token.replace("Bearer ", ""));
            User user = userService.findById(userId);
            Language language = languageService.findById(dto.getLanguageId());

            Progress progress = Progress.builder()
                    .user(user)
                    .language(language)
                    .wordsLearned(0)
                    .lessonsCompleted(0)
                    .quizzesCompleted(0)
                    .averageScore(0f)
                    .streakDays(0)
                    .build();

            Progress saved = progressService.create(progress);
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
            Progress progress = progressService.findById(id);
            return ResponseEntity.ok(convertToDTO(progress));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        try {
            List<Progress> progressList = progressService.findByUserId(userId);
            return ResponseEntity.ok(progressList.stream().map(this::convertToDTO).collect(Collectors.toList()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    @GetMapping("/user/{userId}/language/{languageId}")
    public ResponseEntity<?> getByUserAndLanguage(@PathVariable Long userId, @PathVariable Long languageId) {
        try {
            Progress progress = progressService.findByUserAndLanguage(userId, languageId);
            return ResponseEntity.ok(convertToDTO(progress));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProgressDTO dto) {
        try {
            Progress progress = progressService.findById(id);
            progressService.updateProgress(progress.getUser().getId(), progress.getLanguage().getId(),
                    dto.getWordsLearned(), dto.getLessonsCompleted(), dto.getAverageScore());
            Progress updated = progressService.findById(id);
            return ResponseEntity.ok(convertToDTO(updated));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, String>() {{
                put("error", e.getMessage());
            }});
        }
    }

    private ProgressDTO convertToDTO(Progress progress) {
        return ProgressDTO.builder()
                .id(progress.getId())
                .userId(progress.getUser().getId())
                .languageId(progress.getLanguage().getId())
                .wordsLearned(progress.getWordsLearned())
                .lessonsCompleted(progress.getLessonsCompleted())
                .quizzesCompleted(progress.getQuizzesCompleted())
                .averageScore(progress.getAverageScore())
                .streakDays(progress.getStreakDays())
                .build();
    }
}
