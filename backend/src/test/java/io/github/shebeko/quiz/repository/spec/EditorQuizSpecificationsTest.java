package io.github.shebeko.quiz.repository.spec;

import io.github.shebeko.quiz.annotation.RepositoryTest;
import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.enums.QuizStatus;
import io.github.shebeko.quiz.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.data.jpa.domain.Specification;
import org.junit.jupiter.api.Test;

import static io.github.shebeko.quiz.testsupport.TestEntityFactory.quizBuilder;
import static org.assertj.core.api.Assertions.assertThat;

@RepositoryTest
class EditorQuizSpecificationsTest {

    @Autowired
    TestEntityManager entityManager;

    @Autowired
    QuizRepository quizRepository;

    @Test
    void shouldFilterQuizzesByStatus() {
        Quiz confirmed = createQuiz(1L, "Confirmed question", QuizStatus.CONFIRMED);
        createQuiz(2L, "Uploaded question", QuizStatus.UPLOADED);

        var result = quizRepository.findAll(
                EditorQuizSpecifications.withStatus(QuizStatus.CONFIRMED));

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactly(confirmed.getId());
    }

    @Test
    void shouldReturnAllQuizzesWhenStatusIsNull() {
        Quiz confirmed = createQuiz(1L, "Confirmed question", QuizStatus.CONFIRMED);
        Quiz uploaded = createQuiz(2L, "Uploaded question", QuizStatus.UPLOADED);

        var result = quizRepository.findAll(
                EditorQuizSpecifications.withStatus(null));

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactlyInAnyOrder(confirmed.getId(), uploaded.getId());
    }

    @Test
    void shouldSearchQuizzesByPartialTextIgnoringCase() {
        Quiz matching1 = createQuiz(1L, "The quick brown fox", QuizStatus.UPLOADED);
        Quiz matching2 = createQuiz(2L, "A QUICK introduction", QuizStatus.CONFIRMED);
        createQuiz(3L, "A slow introduction", QuizStatus.CONFIRMED);

        var result = quizRepository.findAll(
                EditorQuizSpecifications.withSearchText("QUI"));

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactlyInAnyOrder(matching1.getId(), matching2.getId());
    }

    @Test
    void shouldIgnoreBlankSearchText() {
        Quiz quiz1 = createQuiz(1L, "First question", QuizStatus.UPLOADED);
        Quiz quiz2 = createQuiz(2L, "Second question", QuizStatus.CONFIRMED);

        var result = quizRepository.findAll(
                EditorQuizSpecifications.withSearchText("   "));

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactlyInAnyOrder(quiz1.getId(), quiz2.getId());
    }

    @Test
    void shouldCombineStatusAndSearchTextFilters() {
        Quiz matching = createQuiz(1L, "Java collections", QuizStatus.CONFIRMED);
        createQuiz(2L, "Java concurrency", QuizStatus.UPLOADED);
        createQuiz(3L, "Spring framework", QuizStatus.CONFIRMED);

        Specification<Quiz> specification = Specification
                .where(EditorQuizSpecifications.withStatus(QuizStatus.CONFIRMED))
                .and(EditorQuizSpecifications.withSearchText("java"));

        var result = quizRepository.findAll(specification);

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactly(matching.getId());
    }

    private Quiz createQuiz(long postId, String question, QuizStatus status) {
        Quiz quiz = quizBuilder(postId)
                .question(question)
                .status(status)
                .build();
        entityManager.persist(quiz);
        return quiz;
    }
}
