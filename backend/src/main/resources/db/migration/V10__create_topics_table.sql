CREATE TABLE topics
(
    topic_id BIGSERIAL PRIMARY KEY,
    name     VARCHAR(255) UNIQUE NOT NULL,
    major    BOOLEAN             NOT NULL
);