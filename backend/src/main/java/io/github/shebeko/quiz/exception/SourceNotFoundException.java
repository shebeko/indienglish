package io.github.shebeko.quiz.exception;

public class SourceNotFoundException extends RuntimeException {

    public SourceNotFoundException(String name) {
        super(String.format("Source '%s' not found", name));
    }

    public SourceNotFoundException(Long id) {
        super(String.format("Source '%d' not found", id));
    }

}
