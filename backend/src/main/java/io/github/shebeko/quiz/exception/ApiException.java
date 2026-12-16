package io.github.shebeko.quiz.exception;

import io.github.shebeko.quiz.enums.api.ApiErrorCode;

public abstract class ApiException extends RuntimeException {

    private final ApiErrorCode errorCode;

    protected ApiException(ApiErrorCode errorCode) {
        this(null, errorCode);
    }

    protected ApiException(String message, ApiErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public ApiErrorCode getErrorCode() {
        return errorCode;
    }
}
