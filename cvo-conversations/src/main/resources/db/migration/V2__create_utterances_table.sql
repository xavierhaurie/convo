CREATE TABLE utterances (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            reply_to_id BIGINT,
                            content TEXT,
                            from_person_id BIGINT,
                            to_person_id BIGINT,
                            conversation_id BIGINT,
                            position INT,
                            role TEXT,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            CONSTRAINT fk_utterances_reply
                                FOREIGN KEY (reply_to_id) REFERENCES utterances(id),
                            CONSTRAINT fk_utterances_conversation
                                FOREIGN KEY (conversation_id) REFERENCES conversations(id)
);
