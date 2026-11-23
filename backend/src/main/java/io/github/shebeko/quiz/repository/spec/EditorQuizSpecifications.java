package io.github.shebeko.quiz.repository.spec;

import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.enums.QuizStatus;
import org.springframework.data.jpa.domain.Specification;

public class EditorQuizSpecifications {

    public static Specification<Quiz> withStatus(QuizStatus status) {
        return (root, query, cb) ->
                status == null
                        ? cb.conjunction()
                        : cb.equal(root.get("status"), status);
    }

    public static Specification<Quiz> withSearchText(String searchText) {
        return (root, query, cb) -> {
            if (searchText == null || searchText.isBlank()) {
                return cb.conjunction();
            }

            return cb.like(
                    cb.lower(root.get("question")),
                    "%" + searchText.trim().toLowerCase() + "%"
            );
        };
    }
}
