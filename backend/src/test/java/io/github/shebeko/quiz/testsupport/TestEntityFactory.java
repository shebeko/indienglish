package io.github.shebeko.quiz.testsupport;

import io.github.shebeko.quiz.entity.Category;
import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.entity.QuizSession;
import io.github.shebeko.quiz.entity.Source;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.BeanUtils;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TestEntityFactory {

    public static Category createCategory(Long id, String name) {
        return createEntity(Category.class, id, name);
    }

    public static Source createSource(Long id, String name) {
        return createEntity(Source.class, id, name);
    }

    public static Quiz assignQuizId(@NonNull Quiz quiz, @NonNull Long id) {
        ReflectionTestUtils.setField(quiz, "id", id);
        return quiz;
    }

    public static QuizSession assignQuizSessionUuid(@NonNull QuizSession session, @NonNull UUID uuid) {
        ReflectionTestUtils.setField(session, "uuid", uuid);
        return session;
    }

    public static QuizBuilder quizBuilder(long postId) {
        return new QuizBuilder(postId);
    }

    public static class QuizBuilder {

        private final long postId;
        private String question = "Test question";
        private QuizStatus status = QuizStatus.UPLOADED;
        private Source source;
        private DifficultyLevel level = DifficultyLevel.MEDIUM;
        private boolean multipleChoice;
        private byte[] picture;
        private final List<Category> categories = new ArrayList<>();

        public QuizBuilder(long postId) {
            this.postId = postId;
        }

        public QuizBuilder question(String question) {
            this.question = question;
            return this;
        }

        public QuizBuilder status(QuizStatus status) {
            this.status = status;
            return this;
        }

        public QuizBuilder source(Source source) {
            this.source = source;
            return this;
        }

        public QuizBuilder level(DifficultyLevel level) {
            this.level = level;
            return this;
        }

        public QuizBuilder picture(byte[] picture) {
            this.picture = picture;
            return this;
        }

        public QuizBuilder multipleChoice(boolean multipleChoice) {
            this.multipleChoice = multipleChoice;
            return this;
        }

        public QuizBuilder categories(Category... categories) {
            this.categories.addAll(List.of(categories));
            return this;
        }

        public Quiz build() {
            Quiz quiz = new Quiz(postId, question);
            quiz.setStatus(status);
            quiz.setSource(source);
            quiz.setDifficultyLevel(level);
            quiz.setPostDate(LocalDateTime.now());
            quiz.setCreatedAt(Instant.now());
            quiz.setPicture(picture);
            quiz.setMultipleChoice(multipleChoice);
            quiz.getCategories().addAll(categories);
            return quiz;
        }
    }

    private static <T> T createEntity(Class<T> entityClass, Long id, String name) {
        T entity = BeanUtils.instantiateClass(entityClass);
        ReflectionTestUtils.setField(entity, "id", id);
        ReflectionTestUtils.setField(entity, "name", name);
        return entity;
    }
}
