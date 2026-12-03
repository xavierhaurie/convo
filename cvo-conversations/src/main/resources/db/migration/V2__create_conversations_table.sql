CREATE TABLE conversations (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         start_utterance_id BIGINT,
                         content TEXT,
                         from_person_id BIGINT,
                         to_person_id BIGINT
);
