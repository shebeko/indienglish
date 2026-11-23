package io.github.shebeko.quiz.dto.api.session;

import io.github.shebeko.quiz.enums.DifficultyLevel;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record CreateQuizSessionRequest(List<Long> categoryIds, @Nullable Long sourceId, @Nullable DifficultyLevel level) {
}
