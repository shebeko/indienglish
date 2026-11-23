CREATE TABLE quiz_sessions
(
    uuid       UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    status     VARCHAR(32) NOT NULL,
    settings   JSONB       NOT NULL,

    CONSTRAINT ck_quiz_session_settings_level
        CHECK (settings ->> 'level' IS NULL
            OR settings ->> 'level' IN ('EASY', 'MEDIUM', 'ADVANCED', 'VERY_DIFFICULT'))
);
