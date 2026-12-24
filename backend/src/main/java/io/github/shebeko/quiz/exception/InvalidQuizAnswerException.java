package io.github.shebeko.quiz.exception;

import io.github.shebeko.quiz.enums.api.ApiErrorCode;

public class InvalidQuizAnswerException extends ApiException {

    public InvalidQuizAnswerException(String message) {
        super(message, ApiErrorCode.INVALID_QUIZ_ANSWER);
    }
}
