package io.github.shebeko.quiz.mapper;

import io.github.shebeko.quiz.dto.api.QuizEditDto;
import io.github.shebeko.quiz.entity.Quiz;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {
        CategoryMapper.class,
        TopicMapper.class,
        SourceMapper.class
})
public interface QuizMapper {

    QuizEditDto toEditDto(Quiz quiz);
}
