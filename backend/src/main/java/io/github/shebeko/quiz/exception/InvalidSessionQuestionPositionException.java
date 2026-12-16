package io.github.shebeko.quiz.exception;

import static io.github.shebeko.quiz.enums.api.ApiErrorCode.INVALID_SESSION_QUESTION_POSITION;

public class InvalidSessionQuestionPositionException extends ApiException {

    public InvalidSessionQuestionPositionException() {
        super(INVALID_SESSION_QUESTION_POSITION);
    }
}
