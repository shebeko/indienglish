CREATE TABLE quiz_stats
(
    quiz_id     BIGINT PRIMARY KEY,
    votes       INTEGER NOT NULL,
    right_votes INTEGER NOT NULL,
    CONSTRAINT ck_quiz_stats_votes
        CHECK (votes >= 0),
    CONSTRAINT ck_quiz_stats_right_votes
        CHECK (right_votes >= 0 AND right_votes <= votes),
    CONSTRAINT fk_quiz_stats_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id)
);