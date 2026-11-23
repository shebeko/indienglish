CREATE TABLE users
(
    username                VARCHAR(255) PRIMARY KEY,
    password                VARCHAR(255) NOT NULL,
    enabled                 BOOLEAN      NOT NULL,
    account_non_expired     BOOLEAN      NOT NULL,
    account_non_locked      BOOLEAN      NOT NULL,
    credentials_non_expired BOOLEAN      NOT NULL
);

CREATE TABLE authorities
(
    id        BIGSERIAL PRIMARY KEY,
    authority VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE users_authorities
(
    username     VARCHAR(255) NOT NULL,
    authority_id BIGINT       NOT NULL,

    PRIMARY KEY (username, authority_id),

    CONSTRAINT fk_users_authorities_users
        FOREIGN KEY (username)
            REFERENCES users (username)
            ON DELETE CASCADE,

    CONSTRAINT fk_users_authorities_authorities
        FOREIGN KEY (authority_id)
            REFERENCES authorities (id)
            ON DELETE CASCADE
);
