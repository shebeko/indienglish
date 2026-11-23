CREATE TABLE sources
(
    source_id BIGSERIAL PRIMARY KEY,
    name      VARCHAR(255) UNIQUE NOT NULL,
    url       VARCHAR(255)
);