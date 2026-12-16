package io.github.shebeko.quiz.exception;

import io.github.shebeko.quiz.enums.api.ApiErrorCode;

import java.util.UUID;

public class SessionResultsNotAvailableException extends ConflictException {

    public SessionResultsNotAvailableException(UUID sessionUuid) {
        super(String.format("Quiz session %s has not been completed yet", sessionUuid),
                ApiErrorCode.SESSION_NOT_COMPLETED);
    }
}
