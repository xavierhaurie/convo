package com.convo.conversation.controller;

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

    @GetMapping("/utterances/{utteranceId}")
    public UtteranceDTO getReply(@PathVariable Long utteranceId) {
        logger.info("getReply() called with utterance id {}", utteranceId);
        return conversationService.getReply(utteranceId);
    }

    @GetMapping("/utterances")
    public List<UtteranceDTO> getAllUtterances() {
        return conversationService.getAllUtterances();
    }

    @PostMapping(value = "/utterances/create", consumes = "multipart/form-data")
    public ResponseEntity<UtteranceDTO> createUtterance(@ModelAttribute UtteranceDTO utteranceDTO) {
        var response = ResponseEntity.status(HttpStatus.CREATED).body(conversationService.createUtterance(utteranceDTO));
        return response;
    }

}
