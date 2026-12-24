package io.github.shebeko.quiz.service;

import io.github.shebeko.quiz.dto.api.session.*;
import io.github.shebeko.quiz.dto.api.CategoryDto;
import io.github.shebeko.quiz.dto.api.SourceDto;
import io.github.shebeko.quiz.dto.api.TopicDto;
import io.github.shebeko.quiz.entity.*;
import io.github.shebeko.quiz.enums.QuizSessionStatus;
import io.github.shebeko.quiz.exception.*;
import io.github.shebeko.quiz.mapper.CategoryMapper;
import io.github.shebeko.quiz.mapper.SourceMapper;
import io.github.shebeko.quiz.repository.*;
import io.github.shebeko.quiz.session.model.QuizSessionSettings;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

import static io.github.shebeko.quiz.util.QuizUtil.getPictureUrl;
import static java.util.stream.Collectors.toSet;

@Service
@RequiredArgsConstructor
public class QuizSessionService {

    private static final int DEFAULT_SESSION_QUESTION_LIMIT = 7;

    private final QuizSessionRepository quizSessionRepository;
    private final QuizSessionQuestionRepository quizSessionQuestionRepository;
    private final QuizRepository quizRepository;
    private final CategoryRepository categoryRepository;
    private final SourceRepository sourceRepository;
    private final CategoryMapper categoryMapper;
    private final SourceMapper sourceMapper;

    @Transactional
    public QuizSessionResponseDto createSession(CreateQuizSessionRequest request) {
        List<Quiz> quizzes = quizRepository.findQuizzesForSession(request.categoryIds(), request.sourceId(), request.level(), DEFAULT_SESSION_QUESTION_LIMIT);
        if (quizzes.isEmpty()) {
            throw new NoQuizzesAvailableException(String.format("No quizzes found for request %s", request));
        }

        QuizSession session = new QuizSession();
        session.setCreatedAt(Instant.now());
        session.setStatus(QuizSessionStatus.IN_PROGRESS);
        session.setSettings(new QuizSessionSettings(request.categoryIds(), request.sourceId(), request.level()));

        List<QuizSessionQuestion> sessionQuestions = new ArrayList<>();
        for (int i = 0; i < quizzes.size(); i++) {
            QuizSessionQuestion sessionQuestion = new QuizSessionQuestion();
            sessionQuestion.setQuizSession(session);
            sessionQuestion.setQuiz(quizzes.get(i));
            sessionQuestion.setQuestionOrder(i + 1);
            sessionQuestions.add(sessionQuestion);
        }
        session.setQuestions(sessionQuestions);

        QuizSession savedSession = quizSessionRepository.save(session);

        return new QuizSessionResponseDto(savedSession.getUuid(), sessionQuestions.size());
    }

    @Transactional(readOnly = true)
    public QuizSessionQuestionDto getSessionQuestion(UUID sessionUuid, int position) {
        QuizSession session = quizSessionRepository.findById(sessionUuid).orElseThrow(() -> new SessionNotFoundException(sessionUuid));
        if ((position <= 0) || (position > session.getQuestions().size()))
            throw new InvalidSessionQuestionPositionException();
        QuizSessionQuestion question = session.getQuestions().get(position - 1);
        Quiz quiz = question.getQuiz();

        return new QuizSessionQuestionDto(
                question.getQuestionOrder(),
                getPictureUrl(quiz.getId()),
                quiz.getQuestion(), quiz.getOptions(), quiz.isMultipleChoice(), question.getSelectedOptions());
    }

    @Transactional(readOnly = true)
    public QuizSessionSummaryDto getSessionSummary(UUID sessionUuid) {
        QuizSession session = quizSessionRepository.findById(sessionUuid).orElseThrow(() -> new SessionNotFoundException(sessionUuid));
        return new QuizSessionSummaryDto(session.getUuid(), quizSessionQuestionRepository.countByQuizSessionUuid(sessionUuid), session.getStatus());
    }

    @Transactional
    public void saveAnswer(UUID sessionUuid, int position, @NonNull Set<String> answer) {
        QuizSession session = quizSessionRepository.findById(sessionUuid).orElseThrow(() -> new SessionNotFoundException(sessionUuid));
        if (session.getStatus() != QuizSessionStatus.IN_PROGRESS) {
            throw new SessionAlreadyCompletedException(sessionUuid);
        }
        QuizSessionQuestion sessionQuestion = session.getQuestions().stream()
                .filter(q -> q.getQuestionOrder() == position)
                .findFirst()
                .orElseThrow(InvalidSessionQuestionPositionException::new);
        Quiz quiz = sessionQuestion.getQuiz();
        validateAnswer(quiz, answer);
        sessionQuestion.setSelectedOptions(answer);
        if (answer.isEmpty()) {
            sessionQuestion.setAnsweredAt(null);
            sessionQuestion.setCorrect(null);
        } else {
            sessionQuestion.setAnsweredAt(Instant.now());
            sessionQuestion.setCorrect(sessionQuestion.getQuiz().getRightOptions().equals(answer));
        }
    }

    @Transactional(readOnly = true)
    public QuizSessionUnansweredResponse unansweredPositions(UUID sessionUuid) {
        QuizSession session = quizSessionRepository.findById(sessionUuid).orElseThrow(() -> new SessionNotFoundException(sessionUuid));
        if (session.getStatus() != QuizSessionStatus.IN_PROGRESS)
            throw new SessionAlreadyCompletedException(sessionUuid);
        Set<Integer> uPositions = session.getQuestions().stream()
                .filter(q -> q.getSelectedOptions().isEmpty())
                .map(QuizSessionQuestion::getQuestionOrder)
                .collect(toSet());
        return new QuizSessionUnansweredResponse(uPositions);
    }

    @Transactional
    public void finishSession(UUID sessionUuid, FinishQuizSessionRequest request) {
        saveAnswer(sessionUuid, request.position(), request.selectedOptions());
        QuizSession session = quizSessionRepository.findById(sessionUuid).orElseThrow(() -> new SessionNotFoundException(sessionUuid));
        session.setStatus(QuizSessionStatus.COMPLETED);
    }

    @Transactional(readOnly = true)
    public QuizSessionResultDto getSessionResults(UUID sessionUuid) {
        QuizSession session = quizSessionRepository.findById(sessionUuid).orElseThrow(() -> new SessionNotFoundException(sessionUuid));
        if (session.getStatus() != QuizSessionStatus.COMPLETED)
            throw new SessionResultsNotAvailableException(sessionUuid);

        List<QuizSessionQuestionResultDto> questions = session.getQuestions().stream().map(q -> {
            Quiz quiz = q.getQuiz();
            List<TopicDto> topics = quiz.getTopics().stream().map(t -> new TopicDto(t.getId(), t.getName())).toList();
            Map<Long, List<CategoryDto>> categories = getCategoriesMap(quiz);

            SourceDto source = new SourceDto(quiz.getSource().getId(), quiz.getSource().getName());
            return new QuizSessionQuestionResultDto(
                    q.getQuestionOrder(), getPictureUrl(quiz.getId()),
                    quiz.getQuestion(), quiz.getOptions(),
                    quiz.isMultipleChoice(), source, topics, categories,
                    q.getSelectedOptions(), quiz.getRightOptions(), q.getCorrect(),
                    quiz.getComment());
        }).toList();
        return new QuizSessionResultDto(questions, getSessionSettings(session));
    }

    private Map<Long, List<CategoryDto>> getCategoriesMap(Quiz quiz) {
        Set<Category> categories = quiz.getCategories();
        Map<Long, List<CategoryDto>> paths = new HashMap<>();
        Set<Long> parentIds = new HashSet<>();

        // Build paths and collect parent IDs
        for (Category category : categories) {
            List<Category> parents = categoryRepository.getParentCategoriesById(category.getId());
            List<CategoryDto> path = new ArrayList<>();
            path.add(categoryMapper.toDto(category));
            for (Category parent : parents) {
                path.add(categoryMapper.toDto(parent));
                parentIds.add(parent.getId());
            }
            paths.put(category.getId(), path);
        }

        // Add chains first, standalone categories afterwards
        Map<Long, List<CategoryDto>> result = new LinkedHashMap<>();
        for (var entry : paths.entrySet()) {
            if (!parentIds.contains(entry.getKey())
                    && entry.getValue().size() > 1) {
                result.put(entry.getKey(), entry.getValue());
            }
        }

        for (var entry : paths.entrySet()) {
            if (!parentIds.contains(entry.getKey())
                    && entry.getValue().size() == 1) {
                result.put(entry.getKey(), entry.getValue());
            }
        }

        return result;
    }

    private QuizSessionSettingsDto getSessionSettings(QuizSession session) {
        Set<Long> categoryIds = new HashSet<>(session.getSettings().categoryIds());
        List<CategoryDto> categoryDtos = categoryIds.isEmpty() ? List.of() :
                categoryRepository.findAllByIdIn(categoryIds).stream().
                        map(categoryMapper::toDto).toList();
        Long sourceId = session.getSettings().sourceId();
        SourceDto sourceDto = sourceId == null ? null : sourceRepository.getById(sourceId).
                map(sourceMapper::toDto).orElse(null);
        return new QuizSessionSettingsDto(categoryDtos, sourceDto, session.getSettings().level());
    }

    private void validateAnswer(Quiz quiz, @NonNull Set<String> answer) {
        if (!quiz.getOptions().keySet().containsAll(answer)) {
            throw new InvalidQuizAnswerException("Answer %s contains unknown options keys".formatted(answer));
        }
        if (!quiz.isMultipleChoice() && answer.size() > 1) {
            throw new InvalidQuizAnswerException("This quiz question allows only one selected option");
        }
    }
}
