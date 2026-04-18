package com.languagelearning.models;

import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "progress")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Progress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "language_id", nullable = false)
    private Language language;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 0")
    private Integer wordsLearned;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 0")
    private Integer lessonsCompleted;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 0")
    private Integer quizzesCompleted;

    @Column(nullable = false, columnDefinition = "FLOAT DEFAULT 0")
    private Float averageScore;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 0")
    private Integer streakDays;

    @Column(name = "last_activity", columnDefinition = "TIMESTAMP")
    private LocalDateTime lastActivity;

    @Column(name = "created_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    @Column(name = "updated_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
