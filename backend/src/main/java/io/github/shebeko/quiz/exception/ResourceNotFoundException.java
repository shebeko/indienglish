package io.github.shebeko.quiz.exception;

import io.github.shebeko.quiz.enums.api.ApiErrorCode;

public class ResourceNotFoundException extends ApiException {

    public ResourceNotFoundException(String msg) {
        super(msg, ApiErrorCode.RESOURCE_NOT_FOUND);
    }
}
