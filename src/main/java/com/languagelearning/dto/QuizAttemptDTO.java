package com.languagelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizAttemptDTO {
    private Long id;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotNull(message = "Quiz ID is required")
    private Long quizId;
    
    private Float score;
    private Integer totalQuestions;
    private Integer correctAnswers;
    private List<QuizAnswerDTO> answers;
    private LocalDateTime attemptedAt;
}
