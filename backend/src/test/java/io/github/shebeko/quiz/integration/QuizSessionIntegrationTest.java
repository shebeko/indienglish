package io.github.shebeko.quiz.integration;

import io.github.shebeko.quiz.config.TestcontainersConfiguration;
import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.dto.api.TopicDto;
import io.github.shebeko.quiz.dto.api.session.*;
import io.github.shebeko.quiz.entity.Category;
import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.entity.Source;
import io.github.shebeko.quiz.entity.Topic;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizSessionStatus;
import io.github.shebeko.quiz.enums.QuizStatus;
import io.github.shebeko.quiz.repository.CategoryRepository;
import io.github.shebeko.quiz.repository.QuizRepository;
import io.github.shebeko.quiz.repository.SourceRepository;
import io.github.shebeko.quiz.repository.TopicRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static io.github.shebeko.quiz.testsupport.TestEntityFactory.quizBuilder;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@Transactional
public class QuizSessionIntegrationTest {

    @Autowired
    private QuizRepository quizRepository;
    @Autowired
    private SourceRepository sourceRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private TopicRepository topicRepository;

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private ObjectMapper objectMapper;

    private Source bbcSource;
    private Source englishGrammarSource;

    private Category vocabulary;
    private Category slang;
    private Category idioms;
    private Category grammar;
    private Category pastSimple;
    private Category conjunctions;
    private Category presentAndPast;

    private Topic transport;
    private Topic airTravel;
    private Topic schoolEducation;
    private Topic learning;
    private Topic people;
    private Topic feelings;

    private static final String PLANE_QUESTION =
            "The cheaper economy class area on a plane is sometimes called ___.";
    private static final String DIFFERENT_MEANING_QUESTION =
            "Which of these expressions has a different meaning to the rest?";
    private static final String WINE_QUESTION =
            "He consumed too much wine ___ fell asleep.";
    private static final String FLYING_HIGH_QUESTION =
            "How do we describe something or someone that is doing very well?";

    @BeforeEach
    void setUp() {
        loadReferenceData();
        saveTestQuizzes();
    }

    @Test
    @DisplayName("Should complete a quiz session and retrieve its results")
    void quizSessionLifecycle_shouldCompleteSuccessfully() throws Exception {
        // 1. Create a new quiz session
        CreateQuizSessionRequest request = new CreateQuizSessionRequest(
                List.of(),
                null,
                null
        );
        MvcTestResult result = mvc.post()
                .uri("/api/quiz-sessions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
                .exchange();

        assertThat(result)
                .hasStatus(HttpStatus.CREATED)
                .bodyJson()
                .convertTo(QuizSessionResponseDto.class)
                .satisfies(response -> {
                    assertThat(response.uuid()).isNotNull();
                    assertThat(response.questionCount()).isEqualTo(4);
                });
        QuizSessionResponseDto response = objectMapper.readValue(
                result.getResponse().getContentAsString(),
                QuizSessionResponseDto.class
        );

        // 2. Fetch the created session's questions one by one
        Set<String> expectedQuestions = Set.of(
                PLANE_QUESTION,
                DIFFERENT_MEANING_QUESTION,
                WINE_QUESTION,
                FLYING_HIGH_QUESTION
        );
        List<QuizSessionQuestionDto> actualQuestions = new ArrayList<>();
        for (int position = 1; position <= response.questionCount(); position++) {
            MvcTestResult questionResult = mvc.get()
                    .uri("/api/quiz-sessions/{uuid}/quizzes?position={position}",
                            response.uuid(), position)
                    .exchange();
            assertThat(questionResult).hasStatusOk();
            QuizSessionQuestionDto question = objectMapper.readValue(
                    questionResult.getResponse().getContentAsString(),
                    QuizSessionQuestionDto.class
            );
            assertThat(question.position()).isEqualTo(position);
            actualQuestions.add(question);
        }

        assertThat(actualQuestions)
                .extracting(QuizSessionQuestionDto::question)
                .containsExactlyInAnyOrderElementsOf(expectedQuestions);

        // 3. Submit answers to the first two questions
        for (QuizSessionQuestionDto question : actualQuestions) {
            Set<String> selectedOptions = switch (question.question()) {
                case PLANE_QUESTION -> Set.of("a");
                case DIFFERENT_MEANING_QUESTION -> Set.of("a");
                default -> null;
            };
            if (selectedOptions == null) {
                continue;
            }
            MvcTestResult answerResult = mvc.patch()
                    .uri("/api/quiz-sessions/{uuid}/quizzes/{position}/answer",
                            response.uuid(), question.position())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(
                            new SaveQuizAnswerRequest(selectedOptions)))
                    .exchange();

            assertThat(answerResult).hasStatus(HttpStatus.NO_CONTENT);
        }

        // 4. Check unanswered questions
        MvcTestResult unansweredResult = mvc.get()
                .uri("/api/quiz-sessions/{uuid}/unanswered", response.uuid())
                .exchange();

        assertThat(unansweredResult).hasStatusOk();
        QuizSessionUnansweredResponse unansweredResponse = objectMapper.readValue(
                unansweredResult.getResponse().getContentAsString(),
                QuizSessionUnansweredResponse.class
        );
        Set<Integer> expectedUnansweredPositions = actualQuestions.stream()
                .filter(question -> !Set.of(
                        PLANE_QUESTION,
                        DIFFERENT_MEANING_QUESTION
                ).contains(question.question()))
                .map(QuizSessionQuestionDto::position)
                .collect(Collectors.toSet());
        assertThat(unansweredResponse.unansweredPositions())
                .containsExactlyInAnyOrderElementsOf(expectedUnansweredPositions);

        // 5. Complete the quiz session with the final answer
        QuizSessionQuestionDto finalQuestion = actualQuestions.stream()
                .filter(question -> question.question().equals(
                        FLYING_HIGH_QUESTION))
                .findFirst()
                .orElseThrow();
        FinishQuizSessionRequest finishRequest = new FinishQuizSessionRequest(
                finalQuestion.position(),
                Set.of("c")
        );
        MvcTestResult finishResult = mvc.post()
                .uri("/api/quiz-sessions/{uuid}/complete", response.uuid())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(finishRequest))
                .exchange();
        assertThat(finishResult).hasStatus(HttpStatus.NO_CONTENT);

        // 6. Verify that the session is completed
        MvcTestResult summaryResult = mvc.get()
                .uri("/api/quiz-sessions/{uuid}", response.uuid())
                .exchange();

        assertThat(summaryResult)
                .hasStatusOk()
                .bodyJson()
                .convertTo(QuizSessionSummaryDto.class)
                .satisfies(summary -> {
                    assertThat(summary.uuid()).isEqualTo(response.uuid());
                    assertThat(summary.questionCount()).isEqualTo(4);
                    assertThat(summary.status()).isEqualTo(QuizSessionStatus.COMPLETED);
                });

        // 7. Retrieve and verify session results
        MvcTestResult resultsResult = mvc.get()
                .uri("/api/quiz-sessions/{uuid}/results", response.uuid())
                .exchange();
        assertThat(resultsResult).hasStatusOk();
        QuizSessionResultDto results = objectMapper.readValue(
                resultsResult.getResponse().getContentAsString(),
                QuizSessionResultDto.class
        );
        assertThat(results.questions()).hasSize(4);

        // Verify answers
        Map<String, QuizSessionQuestionResultDto> questionsByText = results.questions().stream()
                .collect(Collectors.toMap(
                        QuizSessionQuestionResultDto::question,
                        Function.identity()
                ));
        QuizSessionQuestionResultDto planeQuestion = questionsByText.get(PLANE_QUESTION);
        assertThat(planeQuestion.selectedOptions()).containsExactly("a");
        assertThat(planeQuestion.correctOptions()).containsExactly("a");
        assertThat(planeQuestion.isCorrect()).isTrue();
        QuizSessionQuestionResultDto differentMeaningQuestion = questionsByText.get(DIFFERENT_MEANING_QUESTION);
        assertThat(differentMeaningQuestion.selectedOptions()).containsExactly("a");
        assertThat(differentMeaningQuestion.correctOptions()).containsExactly("b");
        assertThat(differentMeaningQuestion.isCorrect()).isFalse();
        QuizSessionQuestionResultDto wineQuestion = questionsByText.get(WINE_QUESTION);
        assertThat(wineQuestion.selectedOptions()).isEmpty();
        assertThat(wineQuestion.correctOptions()).containsExactly("a");
        assertThat(wineQuestion.isCorrect()).isNull();
        QuizSessionQuestionResultDto flyingQuestion = questionsByText.get(FLYING_HIGH_QUESTION);
        assertThat(flyingQuestion.selectedOptions()).containsExactly("c");
        assertThat(flyingQuestion.correctOptions()).containsExactly("c");
        assertThat(flyingQuestion.isCorrect()).isTrue();

        // Verify sources
        assertThat(planeQuestion.source()).isEqualTo(new SourceDto(1L, "BBC Learning English"));
        assertThat(differentMeaningQuestion.source()).isEqualTo(new SourceDto(1L, "BBC Learning English"));
        assertThat(wineQuestion.source()).isEqualTo(new SourceDto(5L, "EnglishGrammar"));
        assertThat(flyingQuestion.source()).isEqualTo(new SourceDto(1L, "BBC Learning English"));

        // Verify topics
        assertThat(planeQuestion.topics())
                .containsExactlyInAnyOrder(
                        new TopicDto(24L, "Transport"),
                        new TopicDto(43L, "Air travel")
                );

        assertThat(differentMeaningQuestion.topics())
                .containsExactlyInAnyOrder(
                        new TopicDto(28L, "School education"),
                        new TopicDto(81L, "Learning")
                );
        assertThat(wineQuestion.topics())
                .containsExactlyInAnyOrder(
                        new TopicDto(83L, "People")
                );

        // Verify category paths
        assertThat(planeQuestion.categories()).containsOnlyKeys(2L, 8L);
        assertThat(planeQuestion.categories().get(2L))
                .extracting(CategoryDto::name)
                .containsExactly("Vocabulary");
        assertThat(planeQuestion.categories().get(8L))
                .extracting(CategoryDto::name)
                .containsExactly("Slang");
        assertThat(differentMeaningQuestion.categories()).containsOnlyKeys(6L);
        assertThat(differentMeaningQuestion.categories().get(6L))
                .extracting(CategoryDto::name)
                .containsExactly("Idioms");
        assertThat(wineQuestion.categories()).containsOnlyKeys(14L, 134L);
        assertThat(wineQuestion.categories().get(14L))
                .extracting(CategoryDto::name)
                .containsExactly("Past simple (I did)", "Present and past", "Grammar");
        assertThat(wineQuestion.categories().get(134L))
                .extracting(CategoryDto::name)
                .containsExactly("Conjunctions and prepositions", "Grammar");
        assertThat(flyingQuestion.categories()).containsOnlyKeys(6L);
        assertThat(flyingQuestion.categories().get(6L))
                .extracting(CategoryDto::name)
                .containsExactly("Idioms");

        // Verify comments
        assertThat(flyingQuestion.comment()).isNotBlank();
        assertThat(differentMeaningQuestion.comment()).isNotBlank();
        assertThat(wineQuestion.comment()).isNull();

        // Verify session settings
        assertThat(results.settings().categories()).isEmpty();
        assertThat(results.settings().source()).isNull();
        assertThat(results.settings().level()).isNull();
    }

    private void loadReferenceData() {
        bbcSource = sourceRepository.getById(1L).orElseThrow();
        englishGrammarSource = sourceRepository.getById(5L).orElseThrow();

        vocabulary = categoryRepository.getById(2L).orElseThrow();
        slang = categoryRepository.getById(8L).orElseThrow();
        idioms = categoryRepository.getById(6L).orElseThrow();
        grammar = categoryRepository.getById(1L).orElseThrow();
        pastSimple = categoryRepository.getById(14L).orElseThrow();
        conjunctions = categoryRepository.getById(134L).orElseThrow();
        presentAndPast = categoryRepository.getById(9L).orElseThrow();

        transport = topicRepository.getById(24L).orElseThrow();
        airTravel = topicRepository.getById(43L).orElseThrow();
        schoolEducation = topicRepository.getById(28L).orElseThrow();
        learning = topicRepository.getById(81L).orElseThrow();
        people = topicRepository.getById(83L).orElseThrow();
        feelings = topicRepository.getById(8L).orElseThrow();
    }

    private void saveTestQuizzes() {
        List<Quiz> quizzes = List.of(
                quizBuilder(10533L)
                        .question(PLANE_QUESTION)
                        .options(Map.of(
                                "a", "cattle class",
                                "b", "lower class",
                                "c", "premium class"
                        ))
                        .rightOptions(Set.of("a"))
                        .source(bbcSource)
                        .topics(transport, airTravel)
                        .categories(vocabulary, slang)
                        .level(DifficultyLevel.VERY_DIFFICULT)
                        .status(QuizStatus.CONFIRMED)
                        .multipleChoice(false)
                        .postDate(LocalDateTime.of(2022, 1, 1, 0, 0))
                        .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                        .build(),
                quizBuilder(10776L)
                        .question(DIFFERENT_MEANING_QUESTION)
                        .options(Map.of(
                                "a", "skive off",
                                "b", "rack one's brain",
                                "c", "play truant",
                                "d", "be absent"
                        ))
                        .rightOptions(Set.of("b"))
                        .source(bbcSource)
                        .topics(schoolEducation, learning)
                        .categories(idioms)
                        .comment("To rack one's brain means to think very hard about something.")
                        .level(DifficultyLevel.ADVANCED)
                        .status(QuizStatus.CONFIRMED)
                        .multipleChoice(false)
                        .postDate(LocalDateTime.of(2022, 1, 1, 0, 0))
                        .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                        .build(),
                quizBuilder(10664L)
                        .question(WINE_QUESTION)
                        .options(Map.of(
                                "a", "and",
                                "b", "but",
                                "c", "so"
                        ))
                        .rightOptions(Set.of("a"))
                        .source(englishGrammarSource)
                        .topics(people)
                        .categories(grammar, pastSimple, conjunctions, presentAndPast)
                        .level(DifficultyLevel.MEDIUM)
                        .status(QuizStatus.CONFIRMED)
                        .multipleChoice(false)
                        .postDate(LocalDateTime.of(2022, 1, 1, 0, 0))
                        .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                        .build(),
                quizBuilder(10542L)
                        .question(FLYING_HIGH_QUESTION)
                        .options(Map.of(
                                "a", "Flying blind",
                                "b", "Flying start",
                                "c", "Flying high",
                                "d", "Flying colours"
                        ))
                        .rightOptions(Set.of("c"))
                        .source(bbcSource)
                        .categories(idioms)
                        .comment("Flying high means being very successful or doing extremely well.")
                        .level(DifficultyLevel.ADVANCED)
                        .status(QuizStatus.CONFIRMED)
                        .multipleChoice(false)
                        .postDate(LocalDateTime.of(2022, 1, 1, 0, 0))
                        .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                        .build(),
                quizBuilder(10416L)
                        .question("If you are in the doghouse, you are ___.")
                        .options(Map.of(
                                "a", "in trouble for annoying someone",
                                "b", "always cheerful and happy",
                                "c", "angry because you are hungry"
                        ))
                        .rightOptions(Set.of("a"))
                        .source(bbcSource)
                        .topics(feelings, people)
                        .categories(idioms)
                        .comment("""
                                If you are in the doghouse, someone is annoyed with you and shows their disapproval.
                                """)
                        .level(DifficultyLevel.MEDIUM)
                        .status(QuizStatus.REJECTED)
                        .multipleChoice(false)
                        .postDate(LocalDateTime.of(2022, 2, 6, 20, 49, 2))
                        .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                        .build()
        );
        quizRepository.saveAll(quizzes);
    }
}
