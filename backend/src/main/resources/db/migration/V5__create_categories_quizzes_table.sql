CREATE TABLE categories_quizzes
(
    category_id BIGINT NOT NULL,
    quiz_id     BIGINT NOT NULL,
    PRIMARY KEY (category_id, quiz_id),
    CONSTRAINT fk_categories_quizzes_categories
        FOREIGN KEY (category_id)
            REFERENCES categories (category_id),
    CONSTRAINT fk_categories_quizzes_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id)
);