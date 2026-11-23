package io.github.shebeko.quiz.dto.api.session;

import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.dto.api.TopicDto;

import java.util.List;
import java.util.Map;
import java.util.Set;

public record QuizSessionQuestionDto(
        int position,
        String pictureUrl,
        String question,
        Map<String, String> options,
        boolean multipleChoice,
//        SourceDto source,
//        List<TopicDto> topics,
//        List<CategoryDto> categories,
        Set<String> selectedOptions) {
}
