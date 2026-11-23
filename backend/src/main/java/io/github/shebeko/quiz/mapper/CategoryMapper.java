package io.github.shebeko.quiz.mapper;

import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryDto toDto(Category category);
}
