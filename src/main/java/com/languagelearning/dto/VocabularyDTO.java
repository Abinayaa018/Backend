package com.languagelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VocabularyDTO {
    private Long id;
    
    @NotNull(message = "Language ID is required")
    private Long languageId;
    
    @NotBlank(message = "Word is required")
    private String word;
    
    @NotBlank(message = "Translation is required")
    private String translation;
    
    private String pronunciation;
    private String example;
    private String category;
    private String difficulty;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
