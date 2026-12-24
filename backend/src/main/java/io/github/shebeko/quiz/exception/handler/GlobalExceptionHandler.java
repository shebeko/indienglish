package io.github.shebeko.quiz.exception.handler;

import io.github.shebeko.quiz.enums.api.ApiErrorCode;
import io.github.shebeko.quiz.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    ProblemDetail handleExceptions(Exception ex, HttpServletRequest request) {
        return switch (ex) {
            case NoQuizzesAvailableException nqae -> createProblemDetail(
                    HttpStatus.UNPROCESSABLE_CONTENT,
                    "No quizzes are available for the selected settings. Try adjusting your filters",
                    nqae.getErrorCode(),
                    request);
            case ResourceNotFoundException rnfe -> createProblemDetail(
                    HttpStatus.NOT_FOUND,
                    rnfe.getMessage(),
                    rnfe.getErrorCode(),
                    request);
            case ConflictException ce -> createProblemDetail(
                    HttpStatus.CONFLICT,
                    ce.getMessage(),
                    ce.getErrorCode(),
                    request);
            case InvalidSessionQuestionPositionException isqpe -> createProblemDetail(
                    HttpStatus.BAD_REQUEST,
                    "The requested question position is invalid for this quiz session",
                    isqpe.getErrorCode(),
                    request);
            case MethodArgumentTypeMismatchException matme -> createProblemDetail(
                    HttpStatus.BAD_REQUEST,
                    "Invalid value %s for parameter '%s' in request '%s'"
                            .formatted(matme.getValue(), matme.getName(), request.getRequestURI()),
                    ApiErrorCode.INVALID_REQUEST_PARAMETER,
                    request);
            case InvalidQuizAnswerException iqae -> createProblemDetail(
                    HttpStatus.BAD_REQUEST,
                    iqae.getMessage(),
                    iqae.getErrorCode(),
                    request);
            case MethodArgumentNotValidException manve -> {
                ProblemDetail problem = createProblemDetail(
                        HttpStatus.BAD_REQUEST,
                        "Request validation failed",
                        ApiErrorCode.INVALID_REQUEST_PARAMETER,
                        request);
                problem.setProperty("errors", getValidationErrors(manve));
                yield problem;
            }
            default -> {
                log.error("An unexpected error occurred", ex);
                yield createProblemDetail(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "An unexpected error occurred",
                        ApiErrorCode.INTERNAL_SERVER_ERROR,
                        request);
            }
        };
    }

    private static ProblemDetail createProblemDetail(HttpStatus status, String detail, ApiErrorCode errorCode, HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setInstance(URI.create(request.getRequestURI()));
        problem.setProperty("code", errorCode.name());
        return problem;
    }

    private static List<Map<String, String>> getValidationErrors(MethodArgumentNotValidException ex) {
        return ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> Map.of(
                        "field", error.getField(),
                        "message", error.getDefaultMessage()))
                .toList();
    }
}
