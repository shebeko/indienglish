package io.github.shebeko.quiz.entity;

import io.github.shebeko.quiz.enums.QuizSessionStatus;
import io.github.shebeko.quiz.session.model.QuizSessionSettings;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name="quiz_sessions")
@NoArgsConstructor
public class QuizSession {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID uuid;

    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    private QuizSessionStatus status;

    @JdbcTypeCode(SqlTypes.JSON)
    private QuizSessionSettings settings;

    @OneToMany(
            mappedBy = "quizSession",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @OrderBy("questionOrder ASC")
    private List<QuizSessionQuestion> questions;
}