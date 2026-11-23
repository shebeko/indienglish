package io.github.shebeko.quiz.service;

import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.entity.Category;
import io.github.shebeko.quiz.exception.CategoryNotFoundException;
import io.github.shebeko.quiz.mapper.CategoryMapper;
import io.github.shebeko.quiz.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryDto getCategory(Long id) {
        return categoryRepository.getDtoById(id).orElseThrow(
                () -> new CategoryNotFoundException(id));
    }

    public List<CategoryDto> getParentCategories(Long id) {
        categoryRepository.getDtoById(id).orElseThrow(
                () -> new CategoryNotFoundException(id));
        return categoryRepository.getParentCategoriesById(id).
                stream().map(categoryMapper::toDto).toList();
    }

    public List<CategoryDto> getSubcategories(Long parentCategoryId) {
        categoryRepository.getDtoById(parentCategoryId).orElseThrow(
                () -> new CategoryNotFoundException(parentCategoryId));
        return categoryRepository.getSubcategories(parentCategoryId);
    }

    public List<CategoryDto> getRootCategories() {
        return categoryRepository.getRootCategories();
    }

    public List<CategoryDto> getAllCategories() {
        return categoryRepository.getAllCategories();
    }
}
