ALTER TABLE conversations
    ADD CONSTRAINT fk_conversations_start_utterance
        FOREIGN KEY (start_utterance_id) REFERENCES utterances(id),
    ADD CONSTRAINT fk_conversations_from_person
        FOREIGN KEY (from_person_id) REFERENCES cvo_persons.persons(id),
    ADD CONSTRAINT fk_conversations_to_person
        FOREIGN KEY (to_person_id) REFERENCES cvo_persons.persons(id);
