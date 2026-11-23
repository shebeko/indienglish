package io.github.shebeko.quiz.dto.api.session;

import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.dto.api.TopicDto;
import io.github.shebeko.quiz.session.model.QuizSessionSettings;

import java.util.List;
import java.util.Map;
import java.util.Set;

public record QuizSessionQuestionResultDto(
        int position,
        String pictureUrl,
        String question,
        Map<String, String> options,
        boolean multipleChoice,
        SourceDto source,
        List<TopicDto> topics,
        Map<Long, List<CategoryDto>> categories,
        Set<String> selectedOptions,
        Set<String> correctOptions,
        Boolean isCorrect,
        String comment
) {
}
