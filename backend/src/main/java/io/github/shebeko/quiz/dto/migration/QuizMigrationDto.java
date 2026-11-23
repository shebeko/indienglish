package io.github.shebeko.quiz.dto.migration;

import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;

import java.time.LocalDateTime;

public record QuizMigrationDto(Long quizId,
                               Long postId,
                               String question,
                               Long sourceId,
                               String comment,
                               QuizStatus status,
                               boolean multipleChoice,
                               DifficultyLevel level,
                               LocalDateTime postDate) {
}