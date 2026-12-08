package com.convo.conversation.controller;

import com.convo.conversation.dto.ConversationDTO;
import com.convo.conversation.dto.UtteranceDTO;
import com.convo.conversation.service.ConversationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ConversationController {

    private final Logger logger = LoggerFactory.getLogger(ConversationController.class);

    private final ConversationService conversationService;

    public ConversationController(ConversationService conversationService) {
        this.conversationService = conversationService;
    }

    @GetMapping("/conversations/{conversationId}")
    public ConversationDTO getReply(@PathVariable Long conversationId) {
        logger.info("getReply() called with conversation id {}", conversationId);
        return conversationService.getConversation(conversationId);
    }

    @GetMapping("/conversations")
    public List<ConversationDTO> getAllConversations() {
        return conversationService.getAllConversations();
    }

    @PutMapping(value = "/conversations", consumes = "multipart/form-data")
    public ResponseEntity<ConversationDTO> createConversation(@ModelAttribute ConversationDTO conversationDTO) {
        var response = ResponseEntity.status(HttpStatus.CREATED).body(conversationService.createConversation(conversationDTO));

        return response;
    }
}
