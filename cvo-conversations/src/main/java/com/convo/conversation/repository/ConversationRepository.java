package com.convo.conversation.repository;

import com.convo.conversation.entity.Utterance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversationRepository extends JpaRepository<Utterance, Long> {
}
