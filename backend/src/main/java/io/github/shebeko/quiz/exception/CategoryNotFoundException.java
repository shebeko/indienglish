package io.github.shebeko.quiz.exception;

import java.util.Set;

public class CategoryNotFoundException extends ResourceNotFoundException {

    public CategoryNotFoundException(Long id) {
        super(String.format("Category with id %d not found", id));
    }

    public CategoryNotFoundException(Set<Long> ids) {
        super(String.format("Some categories were not found: %s", ids));
    }
}
