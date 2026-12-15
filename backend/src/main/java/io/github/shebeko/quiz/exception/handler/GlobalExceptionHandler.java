package io.github.shebeko.quiz.exception.handler;

import io.github.shebeko.quiz.exception.ConflictException;
import io.github.shebeko.quiz.exception.InvalidSessionQuestionPositionException;
import io.github.shebeko.quiz.exception.NoQuizzesAvailableException;
import io.github.shebeko.quiz.exception.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    ProblemDetail handleExceptions(Exception ex) {
        return switch (ex) {
            case NoQuizzesAvailableException _ -> ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No quizzes are available for the selected settings. Try adjusting your filters");
            case ResourceNotFoundException rnfe -> ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                    rnfe.getMessage());
            case ConflictException ce -> ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                    ce.getMessage());
            case InvalidSessionQuestionPositionException _ -> ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                    "The requested question position is invalid for this quiz session");
            default -> {
                log.error("An unexpected error occurred", ex);
                yield ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR,
                        "An unexpected error occurred");
            }
        };
    }
}
