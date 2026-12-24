package io.github.shebeko.quiz.dto.api.session;

import io.github.shebeko.quiz.enums.DifficultyLevel;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.List;

public record CreateQuizSessionRequest(@NotNull List<Long> categoryIds, @Nullable Long sourceId, @Nullable DifficultyLevel level) {
}
