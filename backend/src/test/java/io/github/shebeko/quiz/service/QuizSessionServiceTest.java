package io.github.shebeko.quiz.service;

import io.github.shebeko.quiz.dto.api.session.*;
import io.github.shebeko.quiz.entity.*;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizSessionStatus;
import io.github.shebeko.quiz.enums.QuizStatus;
import io.github.shebeko.quiz.exception.*;
import io.github.shebeko.quiz.mapper.CategoryMapperImpl;
import io.github.shebeko.quiz.mapper.SourceMapperImpl;
import io.github.shebeko.quiz.repository.*;
import io.github.shebeko.quiz.session.model.QuizSessionSettings;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.*;
import java.util.stream.Stream;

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

    @Nested
    @DisplayName("createSession()")
    class CreateSession {

        @Test
        @DisplayName("Should create a session when quizzes are available")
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
        @DisplayName("Should throw an exception when no quizzes are available")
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
    }

    @Nested
    @DisplayName("getSessionQuestion()")
    class GetSessionQuestion {

        @Test
        @DisplayName("Returns question DTO for a valid position")
        void getSessionQuestion_whenPositionIsValid_returnsQuestionDto() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            int position = 2;
            Quiz quiz1 = assignQuizId(quizBuilder(101L)
                    .question("Simple question")
                    .level(DifficultyLevel.EASY)
                    .build(), 1L);
            Quiz quiz2 = assignQuizId(quizBuilder(102L)
                    .question("Advanced question")
                    .multipleChoice(true)
                    .level(DifficultyLevel.ADVANCED)
                    .build(), 2L);
            Quiz quiz3 = assignQuizId(quizBuilder(103L)
                    .question("Very difficult question")
                    .level(DifficultyLevel.VERY_DIFFICULT)
                    .build(), 3L);
            QuizSessionQuestion question1 = createSessionQuestion(1, quiz1);
            QuizSessionQuestion question2 = createSessionQuestion(2, quiz2);
            QuizSessionQuestion question3 = createSessionQuestion(3, quiz3);
            QuizSession session = new QuizSession();
            session.setQuestions(List.of(question1, question2, question3));
            question1.setQuizSession(session);
            question2.setQuizSession(session);
            question3.setQuizSession(session);
            question2.setSelectedOptions(Set.of("b"));
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When
            QuizSessionQuestionDto response =
                    quizSessionService.getSessionQuestion(sessionUuid, 2);

            // Then
            assertThat(response)
                    .isNotNull()
                    .extracting(
                            QuizSessionQuestionDto::position,
                            QuizSessionQuestionDto::pictureUrl,
                            QuizSessionQuestionDto::question,
                            QuizSessionQuestionDto::multipleChoice,
                            QuizSessionQuestionDto::selectedOptions
                    )
                    .containsExactly(
                            2,
                            "/api/quizzes/2/picture",
                            "Advanced question",
                            true,
                            Set.of("b")
                    );
            assertThat(response.options())
                    .isEqualTo(quiz2.getOptions());
        }

        @Test
        @DisplayName("Throws SessionNotFoundException when session does not exist")
        void getSessionQuestion_whenSessionDoesNotExist_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.empty());

            // When
            assertThatThrownBy(() ->
                    quizSessionService.getSessionQuestion(sessionUuid, 1)
            )
                    .isInstanceOf(SessionNotFoundException.class);

            // Then
            verify(quizSessionRepository).findById(sessionUuid);
        }

        @Test
        @DisplayName("Throws InvalidSessionQuestionPositionException when position is zero")
        void getSessionQuestion_whenPositionIsZero_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = createSessionWithQuestions(3);

            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.getSessionQuestion(sessionUuid, 0)
            )
                    .isInstanceOf(InvalidSessionQuestionPositionException.class);
        }

        @Test
        @DisplayName("Throws InvalidSessionQuestionPositionException when position exceeds question count")
        void getSessionQuestion_whenPositionExceedsQuestionCount_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = createSessionWithQuestions(3);

            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When
            assertThatThrownBy(() ->
                    quizSessionService.getSessionQuestion(sessionUuid, 4)
            )
                    .isInstanceOf(InvalidSessionQuestionPositionException.class);
        }
    }

    @Nested
    @DisplayName("getSessionSummary()")
    class GetSessionSummary {

        @Test
        @DisplayName("Returns session summary when session exists")
        void getSessionSummary_whenSessionExists_returnsSummary() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = assignQuizSessionUuid(new QuizSession(), sessionUuid);
            session.setStatus(QuizSessionStatus.IN_PROGRESS);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));
            when(quizSessionQuestionRepository.countByQuizSessionUuid(sessionUuid))
                    .thenReturn(5);

            // When
            QuizSessionSummaryDto response =
                    quizSessionService.getSessionSummary(sessionUuid);

            // Then
            assertThat(response)
                    .extracting(
                            QuizSessionSummaryDto::uuid,
                            QuizSessionSummaryDto::questionCount,
                            QuizSessionSummaryDto::status
                    )
                    .containsExactly(
                            sessionUuid,
                            5,
                            QuizSessionStatus.IN_PROGRESS
                    );

            verify(quizSessionQuestionRepository)
                    .countByQuizSessionUuid(sessionUuid);
        }

        @Test
        @DisplayName("Throws SessionNotFoundException when session does not exist")
        void getSessionSummary_whenSessionDoesNotExist_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.empty());

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.getSessionSummary(sessionUuid)
            ).isInstanceOf(SessionNotFoundException.class);
            verifyNoInteractions(quizSessionQuestionRepository);
        }
    }

    @Nested
    @DisplayName("saveAnswer()")
    class SaveAnswer {

        @ParameterizedTest
        @MethodSource("answerTestCases")
        @DisplayName("Saves answer and evaluates its correctness")
        void saveAnswer_savesAnswerAndEvaluatesCorrectness(
                Set<String> answer, boolean expectedCorrect) {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            Quiz quiz = quizBuilder(101L)
                    .options(Map.of("a", "opt_a", "b", "opt_b"))
                    .rightOptions(Set.of("b"))
                    .build();
            QuizSessionQuestion question = new QuizSessionQuestion();
            question.setQuestionOrder(1);
            question.setQuiz(quiz);
            QuizSession session = new QuizSession();
            session.setStatus(QuizSessionStatus.IN_PROGRESS);
            session.setQuestions(new ArrayList<>(List.of(question)));
            question.setQuizSession(session);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When
            quizSessionService.saveAnswer(sessionUuid, 1, answer);

            // Then
            assertThat(question.getSelectedOptions()).isEqualTo(answer);
            assertThat(question.getCorrect()).isEqualTo(expectedCorrect);
            assertThat(question.getAnsweredAt()).isNotNull();
        }

        @Test
        @DisplayName("Throws SessionAlreadyCompletedException when session is completed")
        void saveAnswer_whenSessionIsCompleted_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = new QuizSession();
            session.setStatus(QuizSessionStatus.COMPLETED);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.saveAnswer(sessionUuid, 1, Set.of("b"))
            ).isInstanceOf(SessionAlreadyCompletedException.class);
        }

        private static Stream<Arguments> answerTestCases() {
            return Stream.of(
                    Arguments.of(Set.of("b"), true),
                    Arguments.of(Set.of("a"), false)
            );
        }

        @Test
        @DisplayName("Throws InvalidQuizAnswerException when answer contains unknown option keys")
        void saveAnswer_whenAnswerContainsUnknownOptionKeys_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            Quiz quiz = quizBuilder(101L).build();
            QuizSessionQuestion question = new QuizSessionQuestion();
            question.setQuestionOrder(1);
            question.setQuiz(quiz);
            QuizSession session = new QuizSession();
            session.setStatus(QuizSessionStatus.IN_PROGRESS);
            session.setQuestions(new ArrayList<>(List.of(question)));
            question.setQuizSession(session);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));
            Set<String> answer = Set.of("u");

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.saveAnswer(sessionUuid, 1, answer))
                    .isInstanceOf(InvalidQuizAnswerException.class)
                    .hasMessage("Answer [u] contains unknown options keys");
            assertThat(question.getSelectedOptions()).isEmpty();
            assertThat(question.getAnsweredAt()).isNull();
            assertThat(question.getCorrect()).isNull();
        }
    }

    @Test
    @DisplayName("Throws InvalidQuizAnswerException when multiple options are selected for single-choice question")
    void saveAnswer_whenMultipleOptionsSelectedForSingleChoice_throwsException() {
        // Given
        UUID sessionUuid = UUID.randomUUID();
        Quiz quiz = quizBuilder(101L)
                .multipleChoice(false)
                .options(Map.of("a", "opt_a", "b", "opt_b"))
                .build();
        QuizSessionQuestion question = new QuizSessionQuestion();
        question.setQuestionOrder(1);
        question.setQuiz(quiz);
        QuizSession session = new QuizSession();
        session.setStatus(QuizSessionStatus.IN_PROGRESS);
        session.setQuestions(new ArrayList<>(List.of(question)));
        question.setQuizSession(session);
        when(quizSessionRepository.findById(sessionUuid))
                .thenReturn(Optional.of(session));
        Set<String> answer = Set.of("a", "b");

        // When / Then
        assertThatThrownBy(() ->
                quizSessionService.saveAnswer(sessionUuid, 1, answer))
                .isInstanceOf(InvalidQuizAnswerException.class)
                .hasMessage("This quiz question allows only one selected option");
        assertThat(question.getSelectedOptions()).isEmpty();
        assertThat(question.getAnsweredAt()).isNull();
        assertThat(question.getCorrect()).isNull();
    }

    @Nested
    @DisplayName("unansweredPositions()")
    class UnansweredPositions {

        @Test
        @DisplayName("Returns positions of unanswered questions")
        void unansweredPositions_whenSessionIsInProgress_returnsUnansweredPositions() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = new QuizSession();
            assignQuizSessionUuid(session, sessionUuid);
            session.setStatus(QuizSessionStatus.IN_PROGRESS);
            QuizSessionQuestion question1 = new QuizSessionQuestion();
            question1.setQuestionOrder(1);
            QuizSessionQuestion question2 = new QuizSessionQuestion();
            question2.setQuestionOrder(2);
            question2.setSelectedOptions(Set.of("a"));
            QuizSessionQuestion question3 = new QuizSessionQuestion();
            question3.setQuestionOrder(3);
            session.setQuestions(List.of(question1, question2, question3));
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When
            QuizSessionUnansweredResponse response =
                    quizSessionService.unansweredPositions(sessionUuid);

            // Then
            assertThat(response.unansweredPositions())
                    .containsExactlyInAnyOrder(1, 3);
        }

        @Test
        @DisplayName("Throws SessionNotFoundException when session does not exist")
        void unansweredPositions_whenSessionDoesNotExist_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.empty());

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.unansweredPositions(sessionUuid)
            ).isInstanceOf(SessionNotFoundException.class);
            verify(quizSessionRepository).findById(sessionUuid);
        }

        @Test
        @DisplayName("Throws SessionAlreadyCompletedException when session is completed")
        void unansweredPositions_whenSessionIsCompleted_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = new QuizSession();
            assignQuizSessionUuid(session, sessionUuid);
            session.setStatus(QuizSessionStatus.COMPLETED);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.unansweredPositions(sessionUuid)
            ).isInstanceOf(SessionAlreadyCompletedException.class);
        }
    }

    @Nested
    @DisplayName("finishSession()")
    class FinishSession {

        @Test
        @DisplayName("Saves the final answer and completes the session")
        void finishSession_whenSessionIsInProgress_savesAnswerAndCompletesSession() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            Quiz quiz = quizBuilder(101L)
                    .options(Map.of("b", "opt_b"))
                    .rightOptions(Set.of("b"))
                    .build();
            assignQuizId(quiz, 1L);
            QuizSessionQuestion question = new QuizSessionQuestion();
            question.setQuestionOrder(1);
            question.setQuiz(quiz);
            QuizSession session = new QuizSession();
            assignQuizSessionUuid(session, sessionUuid);
            session.setStatus(QuizSessionStatus.IN_PROGRESS);
            session.setQuestions(new ArrayList<>(List.of(question)));
            question.setQuizSession(session);
            Set<String> answer = Set.of("b");
            FinishQuizSessionRequest request =
                    new FinishQuizSessionRequest(1, answer);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When
            quizSessionService.finishSession(sessionUuid, request);

            // Then
            assertThat(question.getSelectedOptions()).isEqualTo(answer);
            assertThat(question.getCorrect()).isTrue();
            assertThat(question.getAnsweredAt()).isNotNull();
            assertThat(session.getStatus()).isEqualTo(QuizSessionStatus.COMPLETED);
            verify(quizSessionRepository, times(2)).findById(sessionUuid);
        }

        @Test
        @DisplayName("Does not complete session when saving the final answer fails")
        void finishSession_whenSessionIsAlreadyCompleted_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = new QuizSession();
            assignQuizSessionUuid(session, sessionUuid);
            session.setStatus(QuizSessionStatus.COMPLETED);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));
            FinishQuizSessionRequest request =
                    new FinishQuizSessionRequest(1, Set.of("b"));

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.finishSession(sessionUuid, request)
            ).isInstanceOf(SessionAlreadyCompletedException.class);
            assertThat(session.getStatus()).isEqualTo(QuizSessionStatus.COMPLETED);
            verify(quizSessionRepository, times(1)).findById(sessionUuid);
        }
    }

    @Nested
    @DisplayName("getSessionResults()")
    class GetSessionResults {

        @Test
        @DisplayName("Throws SessionNotFoundException when session does not exist")
        void getSessionResults_whenSessionDoesNotExist_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.empty());

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.getSessionResults(sessionUuid)
            ).isInstanceOf(SessionNotFoundException.class);
            verify(quizSessionRepository).findById(sessionUuid);
            verifyNoInteractions(
                    quizSessionQuestionRepository,
                    categoryRepository,
                    sourceRepository
            );
        }

        @Test
        @DisplayName("Throws SessionResultsNotAvailableException when session is not completed yet")
        void getSessionResults_whenSessionIsNotCompleted_throwsException() {
            // Given
            UUID sessionUuid = UUID.randomUUID();
            QuizSession session = new QuizSession();
            assignQuizSessionUuid(session, sessionUuid);
            session.setStatus(QuizSessionStatus.IN_PROGRESS);
            when(quizSessionRepository.findById(sessionUuid))
                    .thenReturn(Optional.of(session));

            // When / Then
            assertThatThrownBy(() ->
                    quizSessionService.getSessionResults(sessionUuid)
            ).isInstanceOf(SessionResultsNotAvailableException.class);
            verify(quizSessionRepository).findById(sessionUuid);
            verifyNoInteractions(
                    quizSessionQuestionRepository,
                    categoryRepository,
                    sourceRepository
            );
        }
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

    private QuizSessionQuestion createSessionQuestion(int order, Quiz quiz) {
        QuizSessionQuestion question = new QuizSessionQuestion();
        question.setQuestionOrder(order);
        question.setQuiz(quiz);
        return question;
    }

    private QuizSession createSessionWithQuestions(int count) {
        QuizSession session = new QuizSession();
        List<QuizSessionQuestion> questions = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            QuizSessionQuestion question = new QuizSessionQuestion();
            question.setQuestionOrder(i);
            question.setQuizSession(session);
            questions.add(question);
        }

        session.setQuestions(questions);
        return session;
    }
}
