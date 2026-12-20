package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.List;

import static io.github.shebeko.quiz.repository.spec.QuizSpecifications.*;

@Repository
@RequiredArgsConstructor
public class QuizRepositoryCustomImpl implements QuizRepositoryCustom {

    @PersistenceContext
    private final EntityManager entityManager;

    @Override
    public List<Quiz> findQuizzesForSession(List<Long> categoryIds, Long sourceId, DifficultyLevel level, int maxLimit) {
        Specification<Quiz> spec = Specification
                .where(hasConfirmedStatus())
                .and(hasSource(sourceId))
                .and(hasLevel(level))
                .and(belongsToCategories(categoryIds));

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Quiz> query = cb.createQuery(Quiz.class);
        Root<Quiz> root = query.from(Quiz.class);
        Predicate predicate = spec.toPredicate(root, query, cb);

        query.select(root).where(predicate)
                .orderBy(cb.asc(cb.function("random", Double.class)));

        return entityManager.createQuery(query).setMaxResults(maxLimit).getResultList();
    }
}
