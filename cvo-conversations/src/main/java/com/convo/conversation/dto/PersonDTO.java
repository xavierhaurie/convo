package com.convo.conversation.dto;

public record PersonDTO(
        Long id,
        boolean isNpc,
        String name,
        String description,
        String bookFileUuid,
        String role) {
}
