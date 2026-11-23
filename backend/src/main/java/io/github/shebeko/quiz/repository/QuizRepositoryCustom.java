package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.enums.DifficultyLevel;

import java.util.List;

public interface QuizRepositoryCustom {

    List<Quiz> findQuizzesForSession(List<Long> categoryIds, Long sourceId, DifficultyLevel level, int maxLimit);
}
