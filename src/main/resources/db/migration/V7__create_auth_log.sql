CREATE TABLE auth_log(
                         id BIGSERIAL PRIMARY KEY,
                         username VARCHAR(255),
                         token TEXT,
                         issued_at TIMESTAMP,
                         expires_at TIMESTAMP
);