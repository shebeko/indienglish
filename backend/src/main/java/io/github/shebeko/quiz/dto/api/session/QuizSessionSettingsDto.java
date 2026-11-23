package io.github.shebeko.quiz.dto.api.session;

import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.enums.DifficultyLevel;

import java.util.List;

public record QuizSessionSettingsDto(
        List<CategoryDto> categories,
        SourceDto source,
        DifficultyLevel level) {
}
