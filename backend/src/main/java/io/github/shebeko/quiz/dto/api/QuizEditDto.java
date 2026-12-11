package io.github.shebeko.quiz.dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.shebeko.quiz.util.QuizUtil;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

public record QuizEditDto(
        Long id,
        Long postId,
        Map<String, String> options,
        Set<String> rightOptions,
        String question,
        SourceDto source,
        List<TopicDto> topics,
        List<CategoryDto> categories,
        String comment,
        boolean multipleChoice,
        LocalDateTime postDate,
        DifficultyLevel difficultyLevel,
        QuizStatus status) {

    @JsonProperty
    public String pictureUrl() {
        return QuizUtil.getPictureUrl(id);
    }
}
