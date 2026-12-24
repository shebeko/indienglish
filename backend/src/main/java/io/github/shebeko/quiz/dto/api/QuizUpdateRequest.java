package io.github.shebeko.quiz.dto.api;

import io.github.shebeko.quiz.enums.QuizStatus;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.Set;

public record QuizUpdateRequest(
        @NotNull Set<Long> categoryIds,
        @NotNull Set<Long> topicIds,
        @Nullable Long sourceId,
        QuizStatus status,
        String comment) {
}
