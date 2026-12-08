CREATE TABLE conversations (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         start_utterance_id BIGINT,
                         from_person_id BIGINT,
                         to_person_id BIGINT,
                         model_prompt TEXT,
                         system_prompt TEXT,
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP

);
