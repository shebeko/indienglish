package io.github.shebeko.quiz.exception;

public class QuizNotFoundException extends ResourceNotFoundException {

    public QuizNotFoundException(Long quizId) {
        super(String.format("Quiz %d not found", quizId));
    }
}
