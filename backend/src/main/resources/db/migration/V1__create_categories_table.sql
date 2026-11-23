CREATE TABLE categories
(
    category_id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL,
    grammar_point INTEGER
);