package io.github.shebeko.quiz.dto.api.session;

import java.util.List;

public record QuizSessionResultDto(
        List<QuizSessionQuestionResultDto> questions,
        QuizSessionSettingsDto settings) {
}
