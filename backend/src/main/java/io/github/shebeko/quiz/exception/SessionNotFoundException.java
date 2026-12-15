package io.github.shebeko.quiz.exception;

import java.util.UUID;

public class SessionNotFoundException extends ResourceNotFoundException {

    public SessionNotFoundException(UUID sessionUuid) {
        super(String.format("Session %s not found", sessionUuid));
    }
}
