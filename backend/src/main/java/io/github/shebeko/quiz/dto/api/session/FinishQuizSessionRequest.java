package io.github.shebeko.quiz.dto.api.session;

import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record FinishQuizSessionRequest(int position, @NotNull Set<String> selectedOptions) {
}
