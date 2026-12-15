package io.github.shebeko.quiz.exception;

public class SourceNotFoundException extends ResourceNotFoundException {

    public SourceNotFoundException(Long id) {
        super(String.format("Source '%d' not found", id));
    }
}
