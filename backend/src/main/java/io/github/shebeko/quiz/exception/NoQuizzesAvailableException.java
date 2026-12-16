package io.github.shebeko.quiz.exception;

import static io.github.shebeko.quiz.enums.api.ApiErrorCode.NO_QUIZZES_AVAILABLE;

public class NoQuizzesAvailableException extends ApiException {

    public NoQuizzesAvailableException(String msg) {
        super(msg, NO_QUIZZES_AVAILABLE);
    }
}
