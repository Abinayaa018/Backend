package com.languagelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizDTO {
    private Long id;
    
    @NotNull(message = "Language ID is required")
    private Long languageId;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    private Integer difficulty;
    private List<QuestionDTO> questions;
    private LocalDateTime createdAt;
}
