package com.convo.conversation.controller;

import com.convo.conversation.dto.UtteranceDTO;
import com.convo.conversation.service.UtteranceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UtteranceController {

    private final Logger logger = LoggerFactory.getLogger(UtteranceController.class);

    private final UtteranceService utteranceService;

    public UtteranceController(UtteranceService utteranceService) {
        this.utteranceService = utteranceService;
    }

    @GetMapping("/utterances/{utteranceId}")
    public UtteranceDTO getReply(@PathVariable Long utteranceId) {
        logger.info("getReply() called with utterance id {}", utteranceId);
        return utteranceService.getReply(utteranceId);
    }

    @GetMapping("/utterances")
    public List<UtteranceDTO> getAllUtterances() {
        return utteranceService.getAllUtterances();
    }

    @PutMapping(value = "/utterances", consumes = "multipart/form-data")
    public ResponseEntity<UtteranceDTO> createUtterance(@ModelAttribute UtteranceDTO utteranceDTO) {
        var response = ResponseEntity.status(HttpStatus.CREATED).body(utteranceService.createUtterance(utteranceDTO));

        return response;
    }

}
