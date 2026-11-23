package io.github.shebeko.quiz.dto.api;

import io.github.shebeko.quiz.enums.QuizStatus;

import java.util.Set;

public record QuizUpdateRequest(
        Set<Long> categoryIds,
        Set<Long> topicIds,
        Long sourceId,
        QuizStatus status,
        String comment) {
}
