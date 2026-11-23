INSERT INTO users (username,
                   password,
                   enabled,
                   account_non_expired,
                   account_non_locked,
                   credentials_non_expired)
VALUES ('quiz_editor', '$2a$12$VkYJm.DABVlvsQJ7T1dTIuoZ4zxJEh83FeJ8.nBFNpIRqfa/hx4Mq', true, true, true, true);

INSERT INTO authorities (authority)
VALUES ('VIEW_QUIZZES'),
       ('EDIT_QUIZZES');

INSERT INTO users_authorities (username, authority_id)
SELECT 'quiz_editor', id
FROM authorities
WHERE authority IN ('VIEW_QUIZZES', 'EDIT_QUIZZES');
