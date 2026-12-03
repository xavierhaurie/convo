-- database/schema should already exist: cvo_conversations

CREATE TABLE utterances (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         reply_to_id BIGINT,
                         content TEXT,
                         from_person_id BIGINT,
                         to_person_id BIGINT
);
