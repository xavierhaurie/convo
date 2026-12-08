package com.convo.conversation.dto;

import com.convo.conversation.entity.Conversation;

public record ConversationDTO(
        Long id,
        Long startUtteranceId,
        String modelPrompt,
        String systemPrompt,
        Long fromPersonId,
        Long toPersonId) {

    public static ConversationDTO from(Conversation conversation) {
        return new ConversationDTO(
                conversation.getId(),
                conversation.getStartUtteranceId(),
                conversation.getModelPrompt(),
                conversation.getSystemPrompt(),
                conversation.getFromPersonId(),
                conversation.getToPersonId()
        );
    }

    public Conversation toEntity() {
        return new Conversation(
                startUtteranceId,
                systemPrompt,
                modelPrompt,
                fromPersonId,
                toPersonId
        );
    }
}
