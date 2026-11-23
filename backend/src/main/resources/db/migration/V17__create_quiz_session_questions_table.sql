CREATE TABLE quiz_session_questions
(
    id             BIGSERIAL PRIMARY KEY,
    session_uuid   UUID    NOT NULL,
    quiz_id        BIGINT  NOT NULL,
    question_order INTEGER NOT NULL,

    CONSTRAINT fk_quiz_session_questions_quiz_sessions
        FOREIGN KEY (session_uuid)
            REFERENCES quiz_sessions (uuid)
            ON DELETE CASCADE,

    CONSTRAINT fk_quiz_session_questions_quizzes
        FOREIGN KEY (quiz_id)
            REFERENCES quizzes (quiz_id),

    CONSTRAINT uq_session_quiz
        UNIQUE (session_uuid, quiz_id),

    CONSTRAINT uq_session_question_order
        UNIQUE (session_uuid, question_order)
);
