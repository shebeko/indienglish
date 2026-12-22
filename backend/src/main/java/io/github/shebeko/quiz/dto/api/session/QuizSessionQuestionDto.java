package io.github.shebeko.quiz.dto.api.session;

import java.util.Map;
import java.util.Set;

public record QuizSessionQuestionDto(
        int position,
        String pictureUrl,
        String question,
        Map<String, String> options,
        boolean multipleChoice,
        Set<String> selectedOptions) {
}
