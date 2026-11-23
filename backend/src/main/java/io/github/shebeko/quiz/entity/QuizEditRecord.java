package io.github.shebeko.quiz.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "quiz_edit_history")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class QuizEditRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    private String comment;

    @Column(name="changed_at")
    private Instant changedAt;
}