CREATE TABLE quizzes
(
    quiz_id         BIGSERIAL PRIMARY KEY,
    comment         VARCHAR(1000),
    post_id         BIGINT UNIQUE NOT NULL,
    source_id       BIGINT,
    question        VARCHAR(255)  NOT NULL,
    multiple_choice BOOLEAN       NOT NULL,
    level           VARCHAR(20) CHECK (level IN ('EASY', 'MEDIUM', 'ADVANCED', 'VERY_DIFFICULT')),
    post_date       TIMESTAMP     NOT NULL,
    status          VARCHAR(20) CHECK (status IN ('UPLOADED', 'ON_EDIT', 'CONFIRMED', 'SUSPENDED', 'REJECTED')),
    created_at      TIMESTAMPTZ   NOT NULL,
    CONSTRAINT fk_quizzes_sources
        FOREIGN KEY (source_id)
            REFERENCES sources (source_id)
);