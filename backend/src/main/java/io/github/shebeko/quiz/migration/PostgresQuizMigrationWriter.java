package io.github.shebeko.quiz.migration;

import io.github.shebeko.quiz.dto.migration.QuizMigrationDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("migration")
public class PostgresQuizMigrationWriter {

    private final JdbcTemplate postgresJdbcTemplate;

    public PostgresQuizMigrationWriter(@Qualifier("postgresJdbcTemplate") JdbcTemplate postgresJdbcTemplate) {
        this.postgresJdbcTemplate = postgresJdbcTemplate;
    }

    public void writeAll(List<QuizMigrationDto> quizzes) {
        String sql = """
                INSERT INTO quizzes (
                    quiz_id, comment, post_id, source_id, question, multiple_choice, level,
                    post_date, status, created_at)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """;
        postgresJdbcTemplate.batchUpdate(
                sql,
                quizzes,
                100,
                (ps, quiz) -> {
                    ps.setObject(1, quiz.quizId());
                    ps.setString(2, quiz.comment());
                    ps.setObject(3, quiz.postId());
                    ps.setObject(4, quiz.sourceId());
                    ps.setString(5, quiz.question());
                    ps.setBoolean(6, quiz.multipleChoice());
                    ps.setString(7, quiz.level().name());
                    ps.setObject(8, quiz.postDate());
                    ps.setString(9, quiz.status().name());
                }
        );
    }
}