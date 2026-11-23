package io.github.shebeko.quiz.dto.api.session;

import io.github.shebeko.quiz.enums.QuizSessionStatus;

import java.util.UUID;

public record QuizSessionSummaryDto(UUID uuid, int questionCount, QuizSessionStatus status) {
}