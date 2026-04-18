package com.languagelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgressDTO {
    private Long id;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotNull(message = "Language ID is required")
    private Long languageId;
    
    private Integer wordsLearned;
    private Integer lessonsCompleted;
    private Integer quizzesCompleted;
    private Float averageScore;
    private Integer streakDays;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
