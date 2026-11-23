UPDATE quiz_session_questions
SET selected_options = '[]'::jsonb
WHERE selected_options IS NULL;

ALTER TABLE quiz_session_questions
    ALTER COLUMN selected_options SET NOT NULL;
