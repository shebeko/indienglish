CREATE TABLE quiz_options
(
    quiz_id     BIGINT       NOT NULL,
    quiz_option VARCHAR(1)   NOT NULL,
    quiz_value  VARCHAR(255) NOT NULL,
    PRIMARY KEY (quiz_id, quiz_option),
    CONSTRAINT fk_quiz_options_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id)
);