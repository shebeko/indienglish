package io.github.shebeko.quiz.exception.handler;

import io.github.shebeko.quiz.config.SecurityConfig;
import io.github.shebeko.quiz.controller.QuizSessionController;
import io.github.shebeko.quiz.dto.api.session.CreateQuizSessionRequest;
import io.github.shebeko.quiz.dto.api.session.SaveQuizAnswerRequest;
import io.github.shebeko.quiz.enums.api.ApiErrorCode;
import io.github.shebeko.quiz.exception.*;
import io.github.shebeko.quiz.service.QuizSessionService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anySet;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

@WebMvcTest(controllers = {QuizSessionController.class})
@Import(SecurityConfig.class)
public class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    private QuizSessionService sessionService;

    @Test
    @DisplayName("Should return 404 Not Found when a quiz session does not exist")
    void handleResourceNotFound_shouldReturnProblemDetail() {
        // Given
        UUID sessionUuid = UUID.randomUUID();
        when(sessionService.getSessionSummary(sessionUuid))
                .thenThrow(new SessionNotFoundException(
                        sessionUuid));

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quiz-sessions/{uuid}", sessionUuid)
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.NOT_FOUND)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.NOT_FOUND.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.NOT_FOUND.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo("Session %s not found".formatted(sessionUuid)))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("RESOURCE_NOT_FOUND"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo("/api/quiz-sessions/%s".formatted(sessionUuid)));
    }

    @Test
    @DisplayName("Should return 422 Unprocessable Content when no quizzes match the selected settings")
    void handleNoQuizzesAvailable_shouldReturnProblemDetail() {
        // Given
        CreateQuizSessionRequest request = new CreateQuizSessionRequest(
                List.of(),
                null,
                null
        );
        when(sessionService.createSession(request))
                .thenThrow(new NoQuizzesAvailableException
                        (String.format("No quizzes found for request %s", request)));
        // When
        MvcTestResult result = mvc.post()
                .uri("/api/quiz-sessions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.UNPROCESSABLE_CONTENT)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(
                                HttpStatus.UNPROCESSABLE_CONTENT.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.UNPROCESSABLE_CONTENT.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo(
                                "No quizzes are available for the selected settings. Try adjusting your filters"))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("NO_QUIZZES_AVAILABLE"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo("/api/quiz-sessions"));
    }

    @Test
    @DisplayName("Should return 409 Conflict when attempting to answer a completed quiz session")
    void handleSessionAlreadyCompleted_shouldReturnProblemDetail() {
        // Given
        UUID sessionUuid = UUID.randomUUID();
        int position = 1;
        SaveQuizAnswerRequest request = new SaveQuizAnswerRequest(Set.of("a"));

        doThrow(new SessionAlreadyCompletedException(sessionUuid))
                .when(sessionService)
                .saveAnswer(sessionUuid, position, request.selectedOptions());

        // When
        MvcTestResult result = mvc.patch()
                .uri("/api/quiz-sessions/{uuid}/quizzes/{position}/answer",
                        sessionUuid, position)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.CONFLICT)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.CONFLICT.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.CONFLICT.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo(
                                "Quiz session %s has already been completed".formatted(sessionUuid)))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("SESSION_ALREADY_COMPLETED"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo(
                                "/api/quiz-sessions/%s/quizzes/%d/answer".formatted(sessionUuid, position)));
    }

    @Test
    @DisplayName("Should return 409 Conflict when requesting results for an incomplete quiz session")
    void handleSessionResultsNotAvailable_shouldReturnProblemDetail() {
        // Given
        UUID sessionUuid = UUID.randomUUID();
        when(sessionService.getSessionResults(sessionUuid))
                .thenThrow(new SessionResultsNotAvailableException(sessionUuid));

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quiz-sessions/{uuid}/results", sessionUuid)
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.CONFLICT)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.CONFLICT.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.CONFLICT.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo(
                                "Quiz session %s has not been completed yet".formatted(sessionUuid)))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("SESSION_NOT_COMPLETED"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo(
                                "/api/quiz-sessions/%s/results".formatted(sessionUuid)));
    }

    @Test
    @DisplayName("Should return 400 Bad Request when requesting a question with an invalid position")
    void handleInvalidSessionQuestionPosition_shouldReturnProblemDetail() {
        // Given
        UUID sessionUuid = UUID.randomUUID();
        int position = 0;
        when(sessionService.getSessionQuestion(sessionUuid, position))
                .thenThrow(new InvalidSessionQuestionPositionException());

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quiz-sessions/{uuid}/quizzes?position={position}",
                        sessionUuid, position)
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.BAD_REQUEST)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo(
                                "The requested question position is invalid for this quiz session"))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("INVALID_SESSION_QUESTION_POSITION"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo(
                                "/api/quiz-sessions/%s/quizzes".formatted(sessionUuid)));
    }

    @Test
    @DisplayName("Should return 400 Bad Request when the session UUID has an invalid format")
    void handleInvalidUuid_shouldReturnProblemDetail() {
        // Given
        String invalidUuid = "not-a-uuid";

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quiz-sessions/{uuid}", invalidUuid)
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.BAD_REQUEST)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo(
                                "Invalid value %s for parameter '%s' in request '%s'"
                                        .formatted(invalidUuid, "sessionUuid",
                                                "/api/quiz-sessions/%s".formatted(invalidUuid))))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("INVALID_REQUEST_PARAMETER"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo("/api/quiz-sessions/%s".formatted(invalidUuid)));
    }

    @Test
    @DisplayName("Should return 500 Internal Server Error when an unexpected exception occurs")
    void handleUnexpectedException_shouldReturnProblemDetail() {
        // Given
        UUID sessionUuid = UUID.randomUUID();
        when(sessionService.getSessionSummary(sessionUuid))
                .thenThrow(new RuntimeException("Unexpected database error"));

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quiz-sessions/{uuid}", sessionUuid)
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo("An unexpected error occurred"))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("INTERNAL_SERVER_ERROR"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo("/api/quiz-sessions/%s".formatted(sessionUuid)));
    }

    @Test
    @DisplayName("Should return 400 Bad Request when quiz answer is invalid")
    void handleInvalidQuizAnswer_shouldReturnBadRequest() {
        UUID sessionUuid = UUID.randomUUID();
        int position = 1;
        String errorMessage = """
                Answer [u] contains unknown options keys
                """;
        doThrow(new InvalidQuizAnswerException(errorMessage))
                .when(sessionService)
                .saveAnswer(eq(sessionUuid), eq(position), anySet());

        MvcTestResult result = mvc.patch()
                .uri("/api/quiz-sessions/{uuid}/quizzes/{position}/answer",
                        sessionUuid, position)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "selectedOptions": ["u"]
                        }
                        """)
                .exchange();

        assertThat(result)
                .hasStatus(HttpStatus.BAD_REQUEST)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo(errorMessage))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo(ApiErrorCode.INVALID_QUIZ_ANSWER.name()))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo(
                                "/api/quiz-sessions/%s/quizzes/%d/answer"
                                        .formatted(sessionUuid, position)));
    }

    @Test
    @DisplayName("Should return 400 Bad Request when request validation fails")
    void handleMethodArgumentNotValid_shouldReturnProblemDetail() {
        // Given
        UUID sessionUuid = UUID.randomUUID();
        int position = 1;
        String requestBody = """
                {
                    "selectedOptions": null
                }
                """;

        // When
        MvcTestResult result = mvc.patch()
                .uri("/api/quiz-sessions/{uuid}/quizzes/{position}/answer",
                        sessionUuid, position)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody)
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.BAD_REQUEST)
                .bodyJson()
                .hasPathSatisfying("$.title", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.getReasonPhrase()))
                .hasPathSatisfying("$.status", value ->
                        assertThat(value).isEqualTo(HttpStatus.BAD_REQUEST.value()))
                .hasPathSatisfying("$.detail", value ->
                        assertThat(value).isEqualTo("Request validation failed"))
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("INVALID_REQUEST_PARAMETER"))
                .hasPathSatisfying("$.instance", value ->
                        assertThat(value).isEqualTo(
                                "/api/quiz-sessions/%s/quizzes/%d/answer"
                                        .formatted(sessionUuid, position)))
                .hasPathSatisfying("$.errors[0].field", value ->
                        assertThat(value).isEqualTo("selectedOptions"))
                .hasPathSatisfying("$.errors[0].message", value ->
                        assertThat(value).isEqualTo("must not be null"));
    }
}
