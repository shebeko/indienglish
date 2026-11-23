package io.github.shebeko.quiz.dto.api.session;

import java.util.UUID;

public record QuizSessionResponseDto(UUID uuid, int questionCount) {
}