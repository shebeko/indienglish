ALTER TABLE quiz_session_questions
    ADD COLUMN selected_options JSONB,
    ADD COLUMN is_correct       BOOLEAN,
    ADD COLUMN answered_at      TIMESTAMPTZ;
