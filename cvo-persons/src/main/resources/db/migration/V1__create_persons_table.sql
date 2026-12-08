-- database/schema should already exist: cvo_persons

CREATE TABLE persons (
                        id    BIGINT AUTO_INCREMENT PRIMARY KEY,
                        is_npc BOOLEAN NOT NULL DEFAULT TRUE,
                        name  VARCHAR(255),
                        description VARCHAR(1000),
                        book_file_uuid VARCHAR(36),
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        role TEXT
);
