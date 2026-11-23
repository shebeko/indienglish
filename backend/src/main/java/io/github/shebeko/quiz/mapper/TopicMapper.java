package io.github.shebeko.quiz.mapper;

import io.github.shebeko.quiz.dto.api.TopicDto;
import io.github.shebeko.quiz.entity.Topic;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TopicMapper {

    TopicDto toDto(Topic topic);
}
