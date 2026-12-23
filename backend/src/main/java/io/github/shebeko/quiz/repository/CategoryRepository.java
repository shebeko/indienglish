package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.entity.Category;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CategoryRepository extends Repository<Category, Long> {

    Set<Category> findAllByIdIn(Set<Long> ids);

    Optional<Category> getById(Long id);

    @Query("""
            select c.id, c.name
            from Category c
            where c.id = :id
            """)
    Optional<CategoryDto> getDtoById(Long id);

    @Query(value = """
                WITH RECURSIVE parents(adding_category_id, added_category_id, depth) AS (
                    SELECT adding_category_id, added_category_id, 1 AS depth
                    FROM subcategories
                    WHERE added_category_id = :id

                    UNION

                    SELECT subcat.adding_category_id, subcat.added_category_id, p.depth + 1
                    FROM subcategories subcat
                    JOIN parents p
                        ON subcat.added_category_id = p.adding_category_id
            )
                SELECT c.*
                FROM parents p
                JOIN categories c
                    ON p.adding_category_id = c.category_id
                ORDER BY p.depth;
            """, nativeQuery = true)
    List<Category> getParentCategoriesById(@Param("id") long id);

    @Query(value = """
            SELECT cat2.category_id, cat2.name
            FROM categories cat1
            JOIN subcategories subcat ON cat1.category_id = subcat.adding_category_id
            JOIN categories cat2 ON cat2.category_id = subcat.added_category_id
            WHERE cat1.category_id = :id
            ORDER BY cat2.name
            """, nativeQuery = true)
    List<CategoryDto> getSubcategories(@Param("id") long id);

    @Query(value = """
            SELECT cat.category_id, cat.name
            FROM categories cat
            WHERE NOT EXISTS (SELECT 1
                             FROM subcategories subcat
                             WHERE subcat.added_category_id = cat.category_id)
            ORDER BY cat.name
            """, nativeQuery = true)
    List<CategoryDto> getRootCategories();

    @Query("""
            select c.id, c.name
            from Category c
            """)
    List<CategoryDto> getAllCategories();
}
