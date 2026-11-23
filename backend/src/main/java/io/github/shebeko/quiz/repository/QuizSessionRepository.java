package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.entity.QuizSession;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface QuizSessionRepository extends ListCrudRepository<QuizSession, UUID> {
}
