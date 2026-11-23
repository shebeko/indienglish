package io.github.shebeko.quiz.service;

import io.github.shebeko.quiz.dto.api.QuizCardDto;
import io.github.shebeko.quiz.dto.api.QuizEditDto;
import io.github.shebeko.quiz.dto.api.QuizUpdateRequest;
import io.github.shebeko.quiz.entity.Category;
import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.entity.Source;
import io.github.shebeko.quiz.entity.Topic;
import io.github.shebeko.quiz.enums.QuizStatus;
import io.github.shebeko.quiz.exception.CategoryNotFoundException;
import io.github.shebeko.quiz.exception.QuizNotFoundException;
import io.github.shebeko.quiz.exception.SourceNotFoundException;
import io.github.shebeko.quiz.exception.TopicNotFoundException;
import io.github.shebeko.quiz.mapper.QuizMapper;
import io.github.shebeko.quiz.repository.CategoryRepository;
import io.github.shebeko.quiz.repository.QuizRepository;
import io.github.shebeko.quiz.repository.SourceRepository;
import io.github.shebeko.quiz.repository.TopicRepository;
import io.github.shebeko.quiz.repository.spec.EditorQuizSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuizMapper quizMapper;
    private final CategoryRepository categoryRepository;
    private final TopicRepository topicRepository;
    private final SourceRepository sourceRepository;

    @Transactional(readOnly = true)
    public QuizEditDto getQuiz(Long quizId) {
        Quiz quiz = quizRepository.findById(quizId).
                orElseThrow(() -> new QuizNotFoundException(quizId));
        return quizMapper.toEditDto(quiz);
    }

    @Transactional(readOnly = true)
    public List<QuizCardDto> getAllQuizzes(QuizStatus status, String searchText) {
        Specification<Quiz> specification = Specification
                .where(EditorQuizSpecifications.withStatus(status))
                .and(EditorQuizSpecifications.withSearchText(searchText));
        return quizRepository.findBy(specification, query ->
                query.sortBy(Sort.by(Sort.Direction.ASC, "id"))
                        .as(QuizCardDto.class).all());
    }

    @Transactional
    public QuizEditDto update(Long quizId, QuizUpdateRequest request) {
        Quiz quiz = quizRepository.findById(quizId).
                orElseThrow(() -> new QuizNotFoundException(quizId));
        Set<Category> categories = categoryRepository.findAllByIdIn(request.categoryIds());
        Set<Topic> topics = topicRepository.findAllByIdIn(request.topicIds());
        if (categories.size() != request.categoryIds().size()) {
            throw new CategoryNotFoundException(request.categoryIds());
        }
        if (topics.size() != request.topicIds().size()) {
            throw new TopicNotFoundException(request.topicIds());
        }
        Source source = request.sourceId() == null ? null : sourceRepository.getById(request.sourceId()).
                orElseThrow(() -> new SourceNotFoundException(request.sourceId()));
        Set<Category> categoryChains = categories.stream()
                .flatMap(category -> Stream.concat(Stream.of(category), categoryRepository.getParentCategoriesById(category.getId()).stream())).
                collect(Collectors.toSet());

        quiz.setCategories(categoryChains);
        quiz.setTopics(topics);
        quiz.setSource(source);
        quiz.setStatus(request.status());
        quiz.setComment(request.comment());

        return quizMapper.toEditDto(quiz);
    }

    public byte[] loadPicture(Long quizId) {
        return quizRepository.findPictureById(quizId).
                orElseThrow(() -> new QuizNotFoundException(quizId));
    }
}
