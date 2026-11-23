CREATE TABLE quiz_edit_history
(
    id         BIGSERIAL PRIMARY KEY,
    quiz_id    BIGINT      NOT NULL,
    comment    VARCHAR(255),
    changed_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT fk_quiz_edit_history_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id)
);