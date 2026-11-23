package io.github.shebeko.quiz.exception;

import java.util.UUID;

public class UnavailableSessionResults extends RuntimeException {

    public UnavailableSessionResults(UUID sessionUuid) {
        super(String.format("Session %s sessionUuid not complete yet", sessionUuid));
    }
}
