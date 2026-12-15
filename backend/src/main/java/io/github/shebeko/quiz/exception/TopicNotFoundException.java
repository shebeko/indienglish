package io.github.shebeko.quiz.exception;

import java.util.Set;

public class TopicNotFoundException extends ResourceNotFoundException {

    public TopicNotFoundException(String msg) {
        super(msg);
    }

    public TopicNotFoundException(Set<Long> ids) {
        super(String.format("Some topics were not found: %s", ids));
    }
}
