ALTER TABLE quiz_sessions
    ADD CONSTRAINT ck_quiz_sessions_status
        CHECK (status IN ('IN_PROGRESS', 'COMPLETED', 'ABANDONED'));
