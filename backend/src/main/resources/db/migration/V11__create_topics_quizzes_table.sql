CREATE TABLE topics_quizzes
(
    topic_id BIGINT NOT NULL,
    quiz_id  BIGINT NOT NULL,
    PRIMARY KEY (topic_id, quiz_id),
    CONSTRAINT fk_topics_quizzes_topics
        FOREIGN KEY (topic_id)
            REFERENCES topics (topic_id),
    CONSTRAINT fk_topics_quizzes_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id)
);
