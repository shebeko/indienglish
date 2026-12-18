package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.annotation.RepositoryTest;
import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.entity.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@RepositoryTest
public class CategoryRepositoryTest {

    @Autowired
    CategoryRepository categoryRepository;

    @Test
    void shouldGetCategoryDtoById() {
        var category = categoryRepository.getDtoById(1L);
        assertThat(category)
                .isPresent()
                .get()
                .satisfies(dto -> {
                    assertThat(dto.id()).isEqualTo(1L);
                    assertThat(dto.name()).isEqualTo("Grammar");
                });
    }

    @Test
    void shouldReturnEmptyWhenCategoryDoesNotExist() {
        var category = categoryRepository.getDtoById(1_000_000L);
        assertThat(category).isEmpty();
    }

    @Test
    void shouldGetParentCategoriesById() {
        var parentCategories = categoryRepository.getParentCategoriesById(53);
        assertThat(parentCategories)
                .hasSize(2)
                .extracting(Category::getName)
                .containsExactly(
                        "if and wish",
                        "Grammar"
                );
    }

    @Test
    void shouldReturnEmptyListWhenCategoryHasNoParents() {
        var parentCategories = categoryRepository.getParentCategoriesById(1);
        assertThat(parentCategories).isEmpty();
    }

    @Test
    void shouldGetSubcategories() {
        var subcategories = categoryRepository.getSubcategories(50);
        assertThat(subcategories)
                .hasSize(4)
                .extracting(CategoryDto::name)
                .containsExactly(
                        "if I do … and if I did …",
                        "if I had known … I wish I had known …",
                        "if I knew … I wish I knew …",
                        "wish"
                );
    }

    @Test
    void shouldReturnEmptyListWhenCategoryHasNoSubcategories() {
        var subcategories = categoryRepository.getSubcategories(4);
        assertThat(subcategories).isEmpty();
    }

    @Test
    void shouldGetRootCategories() {
        var categories = categoryRepository.getRootCategories();
        assertThat(categories)
                .hasSize(8)
                .extracting(CategoryDto::name)
                .containsExactly(
                        "Collocations",
                        "Grammar",
                        "Idioms",
                        "IELTS",
                        "Phrasal verbs",
                        "Reading",
                        "Slang",
                        "Vocabulary"
                );
    }

    @Test
    void shouldGetAllCategories() {
        var categories = categoryRepository.getAllCategories();
        assertThat(categories).isNotEmpty();
        assertThat(categories).hasSize(159);
    }
}
