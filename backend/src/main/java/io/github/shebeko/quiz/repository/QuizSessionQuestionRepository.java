package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.entity.QuizSessionQuestion;
import org.springframework.data.repository.Repository;

import java.util.UUID;

public interface QuizSessionQuestionRepository extends Repository<QuizSessionQuestion, Long> {

    int countByQuizSessionUuid(UUID uuid);
}
