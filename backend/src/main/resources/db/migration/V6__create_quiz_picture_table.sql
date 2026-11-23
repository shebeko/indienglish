CREATE TABLE quiz_picture
(
    quiz_id BIGINT PRIMARY KEY,
    picture BYTEA,
    CONSTRAINT fk_quiz_picture_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id)
);