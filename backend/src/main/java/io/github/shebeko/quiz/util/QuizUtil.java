package io.github.shebeko.quiz.util;

public class QuizUtil {

    private QuizUtil() {
    }

    public static String getPictureUrl(Long quizId) {
        return "/api/quizzes/%d/picture".formatted(quizId);
    }
}
