package io.github.shebeko.quiz.exception;

import java.util.UUID;

public class SessionAlreadyCompletedException extends RuntimeException {
    public SessionAlreadyCompletedException(UUID sessionUuid) {
        super(String.format("Session %s already completed", sessionUuid));
    }
}