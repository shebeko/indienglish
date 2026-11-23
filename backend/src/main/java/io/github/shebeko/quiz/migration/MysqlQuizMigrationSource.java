package io.github.shebeko.quiz.migration;

import io.github.shebeko.quiz.dto.migration.QuizMigrationDto;
import io.github.shebeko.quiz.enums.DifficultyLevel;
import io.github.shebeko.quiz.enums.QuizStatus;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toSet;

@Component
@Profile("migration")
public class MysqlQuizMigrationSource implements QuizMigrationSource {

    private final JdbcTemplate mysqlJdbcTemplate;

    public MysqlQuizMigrationSource(@Qualifier("mysqlMigrationJdbcTemplate") JdbcTemplate mysqlJdbcTemplate) {
        this.mysqlJdbcTemplate = mysqlJdbcTemplate;
    }

    public List<QuizMigrationDto> readQuizzes() {
        String sql = """
                SELECT quiz_id, post_id, question, source_id, comment,
                       status, multiple_choice, level, post_date, creation_date
                FROM quizzes
                ORDER BY quiz_id
                """;

        return mysqlJdbcTemplate.query(sql, (rs, rowNum) ->
                new QuizMigrationDto(
                        rs.getLong("quiz_id"),
                        rs.getLong("post_id"),
                        rs.getString("question"),
                        rs.getObject("source_id", Long.class),
                        rs.getString("comment"),
                        QuizStatus.valueOf(rs.getString("status")),
                        rs.getBoolean("multiple_choice"),
                        DifficultyLevel.valueOf(rs.getString("level")),
                        rs.getObject("post_date", LocalDateTime.class)
                )
        );
    }

    public Map<Long, Map<String, String>> readOptions() {
        String sql = """
                SELECT quiz_fk, quiz_option, quiz_value
                FROM quiz_options
                ORDER BY quiz_fk
                """;
        try (Stream<OptionRow> rows = mysqlJdbcTemplate.queryForStream(
                sql,
                (rs, rowNum) -> new OptionRow(
                        rs.getLong("quiz_fk"),
                        rs.getString("quiz_option"),
                        rs.getString("quiz_value")
                )
        )) {
            return rows.collect(Collectors.groupingBy(
                    OptionRow::quizId,
                    Collectors.toMap(
                            OptionRow::option,
                            OptionRow::value
                    )
            ));
        }
    }

    public Map<Long, Set<String>> readAnswers() {
        String sql = """
                SELECT quiz_fk, right_option
                FROM quiz_answers
                ORDER BY quiz_fk
                """;
        try (Stream<AnswerRow> rows = mysqlJdbcTemplate.queryForStream(
                sql,
                (rs, rowNum) -> new AnswerRow(
                        rs.getLong("quiz_fk"),
                        rs.getString("right_option")
                )
        )) {
            return rows.collect(Collectors.groupingBy(
                    AnswerRow::quizId,
                    Collectors.mapping(AnswerRow::rightOption,
                            toSet())
            ));
        }
    }

    public Map<Long, QuizMigrationSource.QuizStatsRow> readStats() {
        String sql = """
                SELECT quiz_id, votes, right_votes
                FROM quiz_stats
                ORDER BY quiz_id
                """;

        try (Stream<QuizStatsRow> rows = mysqlJdbcTemplate.queryForStream(
                sql,
                (rs, rowNum) -> new QuizStatsRow(
                        rs.getLong("quiz_id"),
                        rs.getInt("votes"),
                        rs.getInt("right_votes")
                )
        )) {
            return rows.collect(Collectors.toMap(
                    QuizStatsRow::quizId,
                    Function.identity()
            ));
        }
    }

    public Map<Long, Set<Long>> readCategoryIds() {
        String sql = """
                SELECT quiz_fk, category_fk
                FROM ctgrs_qzzs
                ORDER BY quiz_fk
                """;

        try (Stream<CategoryRow> rows = mysqlJdbcTemplate.queryForStream(
                sql,
                (rs, rowNum) -> new CategoryRow(
                        rs.getLong("quiz_fk"),
                        rs.getLong("category_fk")
                )
        )) {
            return rows.collect(Collectors.groupingBy(
                    CategoryRow::quizId,
                    Collectors.mapping(
                            CategoryRow::categoryId,
                            toSet()
                    )
            ));
        }
    }

    @Override
    public Map<Long, Set<Long>> readTopicIds() {
        String sql = """
                SELECT quiz_fk, topic_fk
                FROM tpcs_qzzs
                ORDER BY quiz_fk
                """;
        try (Stream<TopicRow> rows = mysqlJdbcTemplate.queryForStream(sql,
                (rs, num) -> new TopicRow(
                        rs.getLong("quiz_fk"),
                        rs.getLong("topic_fk")))) {
            return rows.collect(Collectors.groupingBy(TopicRow::quizId,
                    Collectors.mapping(TopicRow::topicId, toSet()))
            );
        }
    }

    @Override
    public Stream<PictureRow> readPictures() {
        String sql = """
                SELECT quiz_id, picture
                FROM quiz_picture
                ORDER BY quiz_id
                """;
        return mysqlJdbcTemplate.queryForStream(sql,
                (rs, num) -> new PictureRow(
                        rs.getLong("quiz_id"),
                        rs.getBytes("picture")));
    }

    private record OptionRow(Long quizId, String option, String value) {
    }

    private record AnswerRow(Long quizId, String rightOption) {
    }

    private record CategoryRow(Long quizId, Long categoryId) {
    }

    private record TopicRow(Long quizId, Long topicId) {
    }
}