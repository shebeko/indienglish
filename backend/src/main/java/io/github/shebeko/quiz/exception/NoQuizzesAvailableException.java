package io.github.shebeko.quiz.exception;

public class NoQuizzesAvailableException extends RuntimeException {

    public NoQuizzesAvailableException(String msg) {
        super(msg);
    }
}