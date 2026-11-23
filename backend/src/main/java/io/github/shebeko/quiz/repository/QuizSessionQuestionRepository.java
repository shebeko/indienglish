package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.entity.QuizSessionQuestion;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface QuizSessionQuestionRepository
        extends ListCrudRepository<QuizSessionQuestion, Long> {

    int countByQuizSessionUuid(UUID uuid);
}