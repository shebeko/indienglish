package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.annotation.RepositoryTest;
import io.github.shebeko.quiz.entity.Quiz;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.time.Instant;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@RepositoryTest
public class QuizRepositoryTest {

    @Autowired
    TestEntityManager entityManager;

    @Autowired
    QuizRepository quizRepository;

    private final byte[] picture = {1, 2, 3, 4, 5};

    @Test
    void shouldReturnPictureByQuizId() {
        Long quizId = createQuiz();
        var result = quizRepository.findPictureById(quizId);
        assertThat(result)
                .isPresent()
                .get()
                .isEqualTo(picture);
    }

    @Test
    void shouldReturnEmptyWhenQuizDoesNotExist() {
        var result = quizRepository.findPictureById(1_000_000L);
        assertThat(result).isEmpty();
    }

    private Long createQuiz() {
        Quiz quiz = new Quiz(1L, "Test question");
        quiz.setPicture(picture);
        quiz.setPostDate(LocalDateTime.now());
        quiz.setCreatedAt(Instant.now());
        entityManager.persist(quiz);
        return quiz.getId();
    }
}
