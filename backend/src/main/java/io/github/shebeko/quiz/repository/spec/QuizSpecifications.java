package io.github.shebeko.quiz.repository.spec;

import io.github.shebeko.quiz.entity.Category;
import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class QuizSpecifications {

    public static Specification<Quiz> hasConfirmedStatus() {
        return (root, query, cb) ->
                cb.equal(root.get("status"), QuizStatus.CONFIRMED);
    }

    public static Specification<Quiz> hasSource(Long sourceId) {
        return (root, query, cb) -> {
            if (sourceId == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("source").get("id"), sourceId);
        };
    }

    public static Specification<Quiz> hasLevel(DifficultyLevel level) {
        return (root, query, cb) -> {
            if (level == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("difficultyLevel"), level);
        };
    }

    public static Specification<Quiz> belongsToCategories(
            List<Long> categoryIds) {

        return (root, query, cb) -> {
            if (categoryIds == null || categoryIds.isEmpty()) {
                return cb.conjunction();
            }

            Subquery<Integer> subquery = query.subquery(Integer.class);
            Root<Quiz> correlatedQuiz = subquery.correlate(root);

            Join<Quiz, Category> categoryJoin =
                    correlatedQuiz.join("categories");

            subquery.select(cb.literal(1))
                    .where(categoryJoin.get("id").in(categoryIds));

            return cb.exists(subquery);
        };
    }
}