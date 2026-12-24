package io.github.shebeko.quiz.controller;

import io.github.shebeko.quiz.config.SecurityConfig;
import io.github.shebeko.quiz.dto.api.*;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;
import io.github.shebeko.quiz.service.QuizService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@WebMvcTest(controllers = QuizController.class)
@Import(SecurityConfig.class)
class QuizControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private QuizService quizService;

    @Test
    @DisplayName("Should return a quiz picture with image/jpeg content type")
    void loadPicture_shouldReturnJpegImage() {
        // Given
        Long quizId = 42L;
        byte[] picture = {1, 2, 3, 4, 5};
        when(quizService.loadPicture(quizId)).thenReturn(picture);

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quizzes/{id}/picture", quizId)
                .exchange();

        // Then
        assertThat(result)
                .hasStatusOk()
                .hasContentType(MediaType.IMAGE_JPEG)
                .body()
                .isEqualTo(picture);
    }

    @Test
    @WithMockUser(authorities = "VIEW_QUIZZES")
    @DisplayName("Should return a quiz by ID")
    void getQuiz_shouldReturnQuiz() {
        // Given
        Long quizId = 42L;
        QuizEditDto quiz = new QuizEditDto(
                quizId,
                12345L,
                Map.of("a", "Option A", "b", "Option B"),
                Set.of("a"),
                "Test question",
                new SourceDto(1L, "BBC Learning English"),
                List.of(new TopicDto(24L, "Transport")),
                List.of(new CategoryDto(2L, "Vocabulary")),
                "Test comment",
                false,
                LocalDateTime.of(2026, 12, 1, 12, 0),
                DifficultyLevel.MEDIUM,
                QuizStatus.CONFIRMED
        );
        when(quizService.getQuiz(quizId)).thenReturn(quiz);

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quizzes/{id}", quizId)
                .exchange();

        // Then
        assertThat(result)
                .hasStatusOk()
                .bodyJson()
                .convertTo(QuizEditDto.class)
                .isEqualTo(quiz);
    }

    @Test
    @WithMockUser(authorities = "VIEW_QUIZZES")
    @DisplayName("Should return all quizzes")
    void getAllQuizzes_shouldReturnQuizList() throws Exception {
        // Given
        List<QuizCardDto> quizzes = List.of(
                new QuizCardDto(42L, QuizStatus.CONFIRMED),
                new QuizCardDto(43L, QuizStatus.UPLOADED)
        );
        when(quizService.getAllQuizzes(null, null)).thenReturn(quizzes);

        // When
        MvcTestResult result = mvc.get()
                .uri("/api/quizzes")
                .exchange();

        // Then
        assertThat(result).hasStatusOk();
        List<QuizCardDto> actualQuizzes = objectMapper.readValue(
                result.getResponse().getContentAsString(),
                new TypeReference<>() {
                }
        );
        assertThat(actualQuizzes).isEqualTo(quizzes);
    }

    @Test
    @WithMockUser(authorities = "EDIT_QUIZZES")
    @DisplayName("Should update a quiz")
    void updateQuiz_shouldReturnUpdatedQuiz() {
        // Given
        Long quizId = 42L;
        QuizUpdateRequest request = new QuizUpdateRequest(
                Set.of(2L),
                Set.of(24L),
                1L,
                QuizStatus.CONFIRMED,
                "Updated comment"
        );
        QuizEditDto updatedQuiz = new QuizEditDto(
                quizId,
                12345L,
                Map.of("a", "Option A", "b", "Option B"),
                Set.of("a"),
                "Test question",
                new SourceDto(1L, "BBC Learning English"),
                List.of(new TopicDto(24L, "Transport")),
                List.of(new CategoryDto(2L, "Vocabulary")),
                "Updated comment",
                false,
                LocalDateTime.of(2026, 12, 1, 12, 0),
                DifficultyLevel.MEDIUM,
                QuizStatus.CONFIRMED
        );
        when(quizService.update(quizId, request)).thenReturn(updatedQuiz);

        // When
        MvcTestResult result = mvc.patch()
                .uri("/api/quizzes/{id}", quizId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
                .exchange();

        // Then
        assertThat(result)
                .hasStatusOk()
                .bodyJson()
                .convertTo(QuizEditDto.class)
                .isEqualTo(updatedQuiz);
        verify(quizService).update(quizId, request);
    }

    @Test
    @WithMockUser(authorities = "EDIT_QUIZZES")
    @DisplayName("Should return 400 Bad Request when categoryIds and topicIds are null")
    void updateQuiz_shouldReturnBadRequestWhenIdsAreNull() throws Exception {
        // Given
        long quizId = 42L;

        // When
        MvcTestResult result = mvc.patch()
                .uri("/api/quizzes/{id}", quizId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "categoryIds": null,
                            "topicIds": null,
                            "sourceId": null,
                            "status": "CONFIRMED",
                            "comment": "Updated comment"
                        }
                        """)
                .exchange();

        // Then
        assertThat(result)
                .hasStatus(HttpStatus.BAD_REQUEST)
                .bodyJson()
                .hasPathSatisfying("$.code", value ->
                        assertThat(value).isEqualTo("INVALID_REQUEST_PARAMETER"))
                .hasPathSatisfying("$.errors", errors ->
                        assertThat(errors)
                                .asArray()
                                .hasSize(2));
        verifyNoInteractions(quizService);
    }
}
