package io.github.shebeko.quiz.controller;

import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.mapper.CategoryMapper;
import io.github.shebeko.quiz.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/category/{id}")
    public CategoryDto categoryById(@PathVariable("id") long categoryId) {
        return categoryService.getCategory(categoryId);
    }

    @GetMapping("/category/{id}/parents")
    public List<CategoryDto> parentCategories(@PathVariable("id") long categoryId) {
        return categoryService.getParentCategories(categoryId);
    }

    @GetMapping("/category/{id}/subcategories")
    public List<CategoryDto> subcategories(@PathVariable("id") long parentCategoryId) {
        return categoryService.getSubcategories(parentCategoryId);
    }

    @GetMapping("/root_categories")
    public List<CategoryDto> rootCategories() {
        return categoryService.getRootCategories();
    }

    @GetMapping("/categories")
    public List<CategoryDto> all() {
        return categoryService.getAllCategories();
    }
}
