package io.github.shebeko.quiz.exception;

import io.github.shebeko.quiz.enums.api.ApiErrorCode;

public class ConflictException extends ApiException {

    public ConflictException(String msg, ApiErrorCode code) {
        super(msg, code);
    }
}
