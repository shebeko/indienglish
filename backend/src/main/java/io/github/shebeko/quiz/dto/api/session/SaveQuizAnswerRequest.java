package io.github.shebeko.quiz.dto.api.session;

import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record SaveQuizAnswerRequest(@NotNull Set<String> selectedOptions) {
}
