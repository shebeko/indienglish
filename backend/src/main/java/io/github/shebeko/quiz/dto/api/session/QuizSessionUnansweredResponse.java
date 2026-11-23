package io.github.shebeko.quiz.dto.api.session;

import java.util.Set;

public record QuizSessionUnansweredResponse(Set<Integer> unansweredPositions) {
}
