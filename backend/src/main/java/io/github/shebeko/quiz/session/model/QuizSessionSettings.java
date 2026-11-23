package io.github.shebeko.quiz.session.model;

import io.github.shebeko.quiz.enums.DifficultyLevel;

import java.util.List;

public record QuizSessionSettings (List<Long> categoryIds, Long sourceId, DifficultyLevel level) {
}
