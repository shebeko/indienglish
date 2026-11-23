package io.github.shebeko.quiz.migration;

import io.github.shebeko.quiz.dto.migration.QuizMigrationDto;
import io.github.shebeko.quiz.entity.Quiz;
import org.springframework.stereotype.Component;

@Component
public class QuizMigrationMapper {

    public Quiz toEntity(QuizMigrationDto dto) {
        Quiz quiz = Quiz.forMigration(dto.quizId(), dto.postId(), dto.question());
        quiz.setComment(dto.comment());
        quiz.setStatus(dto.status());
        quiz.setMultipleChoice(dto.multipleChoice());
        quiz.setPostDate(dto.postDate());
        quiz.setDifficultyLevel(dto.level());
        return quiz;
    }
}