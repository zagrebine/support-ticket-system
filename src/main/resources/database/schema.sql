-- 1. Пользователи и сотрудники
CREATE TABLE users (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       email VARCHAR(254) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL
                           CHECK (role IN ('USER', 'SUPPORT')),
                       created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);




-- 2. Заявки
CREATE TABLE tickets (
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         creator_id BIGINT NOT NULL REFERENCES users(id),
                         assignee_id BIGINT REFERENCES users(id),
                         title VARCHAR(200) NOT NULL,
                         description TEXT NOT NULL,
                         category VARCHAR(30) NOT NULL
                             CHECK (category IN ('HARDWARE', 'SOFTWARE', 'NETWORK', 'OTHER')),
                         priority VARCHAR(20) NOT NULL
                             CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH', 'CRITICAL')),
                         status VARCHAR(20) NOT NULL DEFAULT 'OPEN'
                             CHECK (status IN ('OPEN', 'IN_PROGRESS', 'RESOLVED', 'CLOSED')),
                         created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 3. Сообщения в заявках
CREATE TABLE messages (
                          id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          ticket_id BIGINT NOT NULL REFERENCES tickets(id) ON DELETE CASCADE,
                          author_id BIGINT NOT NULL REFERENCES users(id),
                          content TEXT NOT NULL,
                          created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Индексы для часто используемых связей и поиска
CREATE INDEX idx_tickets_creator_id ON tickets(creator_id);
CREATE INDEX idx_tickets_assignee_id ON tickets(assignee_id);
CREATE INDEX idx_messages_ticket_id ON messages(ticket_id);
