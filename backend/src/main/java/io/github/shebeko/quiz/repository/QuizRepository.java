package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface QuizRepository extends JpaRepository<Quiz, Long>, QuizRepositoryCustom, JpaSpecificationExecutor<Quiz> {

    @Query("""
            select q.picture
            from Quiz q
            where q.id = :quizId
            """)
    Optional<byte[]> findPictureById(Long quizId);
}
