package io.github.shebeko.quiz.dto.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.shebeko.quiz.util.QuizUtil;
import io.github.shebeko.quiz.enums.QuizStatus;

public record QuizCardDto(Long id, QuizStatus status) {

    @JsonProperty
    public String pictureUrl() {
        return QuizUtil.getPictureUrl(id);
    }
}
