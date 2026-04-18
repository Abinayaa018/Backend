package com.languagelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizAnswerDTO {
    private Long id;
    
    @NotNull(message = "Quiz Attempt ID is required")
    private Long quizAttemptId;
    
    @NotNull(message = "Question ID is required")
    private Long questionId;
    
    @NotNull(message = "User Answer is required")
    private String userAnswer;
    
    private Boolean isCorrect;
}
