package io.github.shebeko.quiz.mapper;

import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.entity.Source;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SourceMapper {

    SourceDto toDto(Source source);
}
