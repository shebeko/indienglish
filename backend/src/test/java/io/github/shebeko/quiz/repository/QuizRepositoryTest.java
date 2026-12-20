package io.github.shebeko.quiz.repository;

import io.github.shebeko.quiz.annotation.RepositoryTest;
import io.github.shebeko.quiz.entity.Category;
import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.entity.Source;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.util.List;

import static io.github.shebeko.quiz.testsupport.TestEntityFactory.*;
import static org.assertj.core.api.Assertions.assertThat;

@RepositoryTest
public class QuizRepositoryTest {

    @Autowired
    TestEntityManager entityManager;

    @Autowired
    QuizRepository quizRepository;

    @Test
    void shouldReturnPictureByQuizId() {
        byte[] picture = {1, 2, 3, 4, 5};
        Long quizId = createQuiz(1L, picture);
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

    @Test
    void shouldReturnOnlyConfirmedQuizzes() {
        Quiz confirmed1 = createQuiz(1L, QuizStatus.CONFIRMED);
        Quiz confirmed2 = createQuiz(2L, QuizStatus.CONFIRMED);
        createQuiz(3L, QuizStatus.UPLOADED);
        createQuiz(4L, QuizStatus.ON_EDIT);
        createQuiz(5L, QuizStatus.SUSPENDED);
        createQuiz(6L, QuizStatus.REJECTED);

        var result = quizRepository.findQuizzesForSession(
                List.of(), null, null, 10);

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactlyInAnyOrder(confirmed1.getId(), confirmed2.getId());
    }

    @Test
    void shouldFilterQuizzesBySource() {
        Source source1 = createSource("Source 1");
        Source source2 = createSource("Source 2");
        Quiz quiz1 = createQuiz(1L, source1, QuizStatus.CONFIRMED);
        Quiz quiz2 = createQuiz(2L, source1, QuizStatus.CONFIRMED);
        createQuiz(3L, source2, QuizStatus.CONFIRMED);

        var result = quizRepository.findQuizzesForSession(
                List.of(), source1.getId(), null, 10);

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactlyInAnyOrder(quiz1.getId(), quiz2.getId());
    }

    @Test
    void shouldFilterQuizzesByDifficultyLevel() {
        createQuiz(1L, null, DifficultyLevel.EASY, QuizStatus.CONFIRMED);
        Quiz mediumQuiz = createQuiz(2L, null, DifficultyLevel.MEDIUM, QuizStatus.CONFIRMED);
        createQuiz(3L, null, DifficultyLevel.ADVANCED, QuizStatus.CONFIRMED);

        var result = quizRepository.findQuizzesForSession(
                List.of(), null, DifficultyLevel.MEDIUM, 10);

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactly(mediumQuiz.getId());
    }

    @Test
    void shouldFilterQuizzesByCategories() {
        Category category1 = entityManager.find(Category.class, 1L);
        Category category2 = entityManager.find(Category.class, 2L);
        Category category3 = entityManager.find(Category.class, 3L);
        Quiz quiz1 = createQuiz(1L, QuizStatus.CONFIRMED, category1);
        Quiz quiz2 = createQuiz(2L, QuizStatus.CONFIRMED, category2);
        createQuiz(3L, QuizStatus.CONFIRMED, category3);

        var result = quizRepository.findQuizzesForSession(
                List.of(category1.getId(), category2.getId()), null, null, 10);

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactlyInAnyOrder(quiz1.getId(), quiz2.getId());
    }

    @Test
    void shouldReturnQuizOnlyOnceWhenItMatchesMultipleCategories() {
        Category category1 = entityManager.find(Category.class, 1L);
        Category category2 = entityManager.find(Category.class, 2L);
        Quiz quiz = createQuiz(1L, QuizStatus.CONFIRMED, category1, category2);

        var result = quizRepository.findQuizzesForSession(
                List.of(category1.getId(), category2.getId()), null, null, 10);

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactly(quiz.getId());
    }

    @Test
    void shouldApplyAllFiltersTogether() {
        Source source1 = createSource("Source 1");
        Source source2 = createSource("Source 2");
        Category category1 = entityManager.find(Category.class, 1L);
        Category category2 = entityManager.find(Category.class, 2L);
        Quiz matchingQuiz = createQuiz(1L, source1, DifficultyLevel.ADVANCED, QuizStatus.CONFIRMED, category1);
        createQuiz(2L, source1, DifficultyLevel.EASY, QuizStatus.CONFIRMED, category1);
        createQuiz(3L, source2, DifficultyLevel.ADVANCED, QuizStatus.CONFIRMED, category1);
        createQuiz(4L, source1, DifficultyLevel.ADVANCED, QuizStatus.CONFIRMED, category2);
        createQuiz(5L, source1, DifficultyLevel.ADVANCED, QuizStatus.UPLOADED, category1);

        var result = quizRepository.findQuizzesForSession(
                List.of(category1.getId()),
                source1.getId(),
                DifficultyLevel.ADVANCED,
                10);

        assertThat(result)
                .extracting(Quiz::getId)
                .containsExactly(matchingQuiz.getId());
    }

    @Test
    void shouldRespectMaxLimit() {
        createQuiz(1L, QuizStatus.CONFIRMED);
        createQuiz(2L, QuizStatus.CONFIRMED);
        createQuiz(3L, QuizStatus.CONFIRMED);

        var result = quizRepository.findQuizzesForSession(
                List.of(), null, null, 2);

        assertThat(result).hasSize(2);
    }

    private Long createQuiz(long postId, byte[] picture) {
        Quiz quiz = quizBuilder(postId).picture(picture).build();
        entityManager.persist(quiz);
        return quiz.getId();
    }

    private Quiz createQuiz(long postId, QuizStatus status, Category... categories) {
        Quiz quiz = quizBuilder(postId)
                .status(status)
                .categories(categories)
                .build();
        entityManager.persist(quiz);
        return quiz;
    }

    private Quiz createQuiz(long postId, Source source, DifficultyLevel level, QuizStatus status, Category... categories) {
        Quiz quiz = quizBuilder(postId)
                .source(source)
                .level(level)
                .status(status)
                .categories(categories)
                .build();
        entityManager.persist(quiz);
        return quiz;
    }

    private Quiz createQuiz(long postId, Source source, QuizStatus status, Category... categories) {
        Quiz quiz = quizBuilder(postId)
                .source(source)
                .status(status)
                .categories(categories)
                .build();
        entityManager.persist(quiz);
        return quiz;
    }

    private Source createSource(String name) {
        Source source = new Source();
        source.setName(name);
        entityManager.persist(source);
        return source;
    }
}
