package io.github.shebeko.quiz.exception;

import java.util.UUID;

public class SessionAlreadyCompletedException extends ConflictException {

    public SessionAlreadyCompletedException(UUID sessionUuid) {
        super(String.format("Quiz session %s has already been completed", sessionUuid));
    }
}
