package io.github.shebeko.quiz.migration;

import io.github.shebeko.quiz.dto.migration.QuizMigrationDto;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public interface QuizMigrationSource {

    List<QuizMigrationDto> readQuizzes();

    Map<Long, Map<String, String>> readOptions();

    Map<Long, Set<String>> readAnswers();

    Map<Long, QuizStatsRow> readStats();

    Map<Long, Set<Long>> readCategoryIds();

    Map<Long, Set<Long>> readTopicIds();

    Stream<PictureRow> readPictures();

    record QuizStatsRow(Long quizId, Integer votes, Integer rightVotes) {
    }

    record PictureRow(Long quizId, byte[] picture) {}
}