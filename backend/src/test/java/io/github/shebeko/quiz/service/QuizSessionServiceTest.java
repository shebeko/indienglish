package io.github.shebeko.quiz.service;

import io.github.shebeko.quiz.dto.api.session.CreateQuizSessionRequest;
import io.github.shebeko.quiz.dto.api.session.QuizSessionResponseDto;
import io.github.shebeko.quiz.entity.*;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizSessionStatus;
import io.github.shebeko.quiz.enums.QuizStatus;
import io.github.shebeko.quiz.exception.NoQuizzesAvailableException;
import io.github.shebeko.quiz.mapper.CategoryMapperImpl;
import io.github.shebeko.quiz.mapper.SourceMapperImpl;
import io.github.shebeko.quiz.repository.*;
import io.github.shebeko.quiz.session.model.QuizSessionSettings;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static io.github.shebeko.quiz.testsupport.TestEntityFactory.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class QuizSessionServiceTest {

    QuizSessionService quizSessionService;
    @Mock
    QuizSessionRepository quizSessionRepository;
    @Mock
    QuizSessionQuestionRepository quizSessionQuestionRepository;
    @Mock
    QuizRepository quizRepository;
    @Mock
    CategoryRepository categoryRepository;
    @Mock
    SourceRepository sourceRepository;

    @BeforeEach
    void setUp() {
        quizSessionService = new QuizSessionService(
                quizSessionRepository,
                quizSessionQuestionRepository,
                quizRepository,
                categoryRepository,
                sourceRepository,
                new CategoryMapperImpl(),
                new SourceMapperImpl()
        );
    }

    @Test
    void createSession_whenQuizzesAvailable_returnsSessionResponse() {
        // Given
        Source source = createSource(9L, "test source");
        Category c1 = createCategory(200L, "category 200");
        Category c2 = createCategory(300L, "category 300");
        Category c3 = createCategory(400L, "category 400");
        DifficultyLevel lvl = DifficultyLevel.MEDIUM;
        final int LIMIT = 7;
        CreateQuizSessionRequest request = new CreateQuizSessionRequest(
                List.of(c1.getId(), c2.getId(), c3.getId()),
                source.getId(),
                lvl
        );
        List<Quiz> quizzes = createQuizzes(LIMIT, source, lvl, c1, c2, c3);
        when(quizRepository.findQuizzesForSession(
                request.categoryIds(),
                request.sourceId(),
                request.level(),
                LIMIT
        )).thenReturn(quizzes);
        final UUID randomUuid = UUID.randomUUID();
        when(quizSessionRepository.save(any(QuizSession.class)))
                .thenAnswer(invocation -> {
                    QuizSession session = invocation.getArgument(0);
                    ReflectionTestUtils.setField(session, "uuid", randomUuid);
                    return session;
                });

        // When
        var response = quizSessionService.createSession(request);

        // Then
        assertThat(response)
                .isNotNull()
                .extracting(
                        QuizSessionResponseDto::uuid,
                        QuizSessionResponseDto::questionCount
                )
                .containsExactly(randomUuid, LIMIT);

        ArgumentCaptor<QuizSession> captor =
                ArgumentCaptor.forClass(QuizSession.class);

        verify(quizSessionRepository).save(captor.capture());

        QuizSession savedSession = captor.getValue();

        assertThat(savedSession.getUuid()).isEqualTo(randomUuid);
        assertThat(savedSession.getCreatedAt()).isNotNull();
        assertThat(savedSession.getStatus()).isEqualTo(QuizSessionStatus.IN_PROGRESS);

        assertThat(savedSession.getSettings())
                .isNotNull()
                .satisfies((QuizSessionSettings settings) -> {
                    assertThat(settings.categoryIds())
                            .containsExactlyInAnyOrder(200L, 300L, 400L);
                    assertThat(settings.sourceId()).isEqualTo(9L);
                    assertThat(settings.level()).isEqualTo(DifficultyLevel.MEDIUM);
                });

        assertThat(savedSession.getQuestions())
                .hasSize(LIMIT)
                .extracting(QuizSessionQuestion::getQuestionOrder)
                .containsExactly(1, 2, 3, 4, 5, 6, 7);

        assertThat(savedSession.getQuestions())
                .extracting(QuizSessionQuestion::getQuiz)
                .containsExactlyElementsOf(quizzes);

        assertThat(savedSession.getQuestions())
                .allSatisfy(question -> {
                    assertThat(question.getQuizSession()).isSameAs(savedSession);
                    assertThat(question.getSelectedOptions()).isEmpty();
                });
    }

    @Test
    void createSession_whenNoQuizzesAvailable_throwsException() {
        // Given
        CreateQuizSessionRequest request = new CreateQuizSessionRequest(
                List.of(), null, null);
        when(quizRepository.findQuizzesForSession(any(), any(), any(), anyInt()))
                .thenReturn(List.of());

        // When / Then
        assertThatThrownBy(() -> quizSessionService.createSession(request))
                .isInstanceOf(NoQuizzesAvailableException.class);
        verify(quizSessionRepository, never()).save(any(QuizSession.class));
    }

    private List<Quiz> createQuizzes(int quantity, Source source, DifficultyLevel lvl, Category... categories) {
        List<Quiz> quizzes = new ArrayList<>();
        for (int i = 1; i <= quantity; i++) {
            quizzes.add(createQuiz(i, source, lvl, QuizStatus.CONFIRMED, categories));
        }
        return quizzes;
    }

    private Quiz createQuiz(long postId, Source source, DifficultyLevel level, QuizStatus status, Category... categories) {
        return quizBuilder(postId)
                .source(source)
                .level(level)
                .status(status)
                .categories(categories)
                .build();
    }
}
