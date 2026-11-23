package io.github.shebeko.quiz.dto.api.session;

import java.util.Set;

public record SaveQuizAnswerRequest(Set<String> selectedOptions) {
}
