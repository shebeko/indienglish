package io.github.shebeko.quiz.migration;

import io.github.shebeko.quiz.dto.migration.QuizMigrationDto;
import io.github.shebeko.quiz.entity.Category;
import io.github.shebeko.quiz.entity.Quiz;
import io.github.shebeko.quiz.entity.Topic;
import io.github.shebeko.quiz.repository.CategoryRepository;
import io.github.shebeko.quiz.repository.QuizRepository;
import io.github.shebeko.quiz.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@Profile("migration")
@RequiredArgsConstructor
public class PostgresMigrationService {

    private final QuizMigrationSource source;
    private final QuizRepository quizRepository;
    private final CategoryRepository categoryRepository;
    private final TopicRepository topicRepository;
    private final PostgresQuizMigrationWriter writer;

    @Transactional
    public void migrate() {
        List<QuizMigrationDto> quizDtos = source.readQuizzes();
        writer.writeAll(quizDtos);
        List<Long> quizIds = quizDtos.stream().map(QuizMigrationDto::quizId).toList();
        List<Quiz> quizzes = quizRepository.findAllById(quizIds);
        if (quizzes.size() != quizDtos.size()) {
            throw new IllegalStateException(
                    "Expected " + quizDtos.size()
                            + " quizzes, but found " + quizzes.size()
            );
        }
        var options = source.readOptions();
        var answers = source.readAnswers();
        var categoryIds = source.readCategoryIds();
        var topicIds = source.readTopicIds();
        var stats = source.readStats();
        for (Quiz quiz : quizzes) {
            quiz.setOptions(options.getOrDefault(quiz.getId(), Map.of()));
            quiz.setRightOptions(answers.getOrDefault(quiz.getId(), Set.of()));
            var quizStats = stats.get(quiz.getId());
            if (quizStats == null) {
                throw new IllegalStateException(
                        "Missing statistics for quiz " + quiz.getId()
                );
            }
            quiz.setVotes(quizStats.votes());
            quiz.setRightVotes(quizStats.rightVotes());
            Set<Topic> topics = topicRepository.findAllByIdIn(topicIds.getOrDefault(quiz.getId(), Set.of()));
            quiz.setTopics(topics);
            Set<Category> categories = categoryRepository.findAllByIdIn(categoryIds.getOrDefault(quiz.getId(), Set.of()));
            quiz.setCategories(categories);
        }
        Map<Long, Quiz> quizzesById = quizzes.stream()
                .collect(Collectors.toMap(Quiz::getId, Function.identity()));
        try (Stream<QuizMigrationSource.PictureRow> pictures = source.readPictures()) {
            pictures.forEach(pictureData -> {
                Quiz quiz = quizzesById.get(pictureData.quizId());
                if (quiz == null) {
                    throw new IllegalStateException(
                            "Picture references unknown quiz "
                                    + pictureData.quizId()
                    );
                }
                quiz.setPicture(pictureData.picture());
            });
        }
    }
}