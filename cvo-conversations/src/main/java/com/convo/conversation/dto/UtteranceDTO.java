package com.convo.conversation.dto;

import com.convo.conversation.entity.Utterance;

public record UtteranceDTO(
        Long id,
        Long replyToId,
        String content,
        Long fromPersonId,
        Long toPersonId,
        Long conversationId,
        String role,
        Integer position) {

    public static UtteranceDTO from(Utterance utterance) {
        return new UtteranceDTO(
                utterance.getId(),
                utterance.getReplyToId(),
                utterance.getContent(),
                utterance.getFromPersonId(),
                utterance.getToPersonId(),
                utterance.getConversationId(),
                utterance.getRole(),
                utterance.getPosition()
        );
    }

    public Utterance toEntity() {
        return new Utterance(
                replyToId,
                content,
                fromPersonId,
                toPersonId,
                conversationId,
                role,
                position
        );
    }
}
