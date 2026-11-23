CREATE TABLE quiz_answers
(
    quiz_id      BIGINT     NOT NULL,
    right_option VARCHAR(1) NOT NULL,
    PRIMARY KEY (quiz_id, right_option),
    CONSTRAINT fk_quiz_answers_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id)
);