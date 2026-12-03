package com.convo.conversation.service;

import com.convo.conversation.dto.UtteranceDTO;
import com.convo.conversation.repository.ConversationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ConversationService {

    private final Logger logger = LoggerFactory.getLogger(ConversationService.class);

    private final ConversationRepository conversationRepository;

    public ConversationService(ConversationRepository conversationsRepository) {
        this.conversationRepository = conversationsRepository;
    }

    public UtteranceDTO getReply(Long replyId) {
        return conversationRepository.findById(replyId)
                .map(UtteranceDTO::from)
                .orElseThrow(() -> new NoSuchElementException("Utterance not found: " + replyId));
    }

    public List<UtteranceDTO> getAllUtterances() {
        return conversationRepository.findAll().stream()
                .map(UtteranceDTO::from)
                .toList();
    }

    public UtteranceDTO createUtterance(UtteranceDTO utteranceDTO) {
        logger.info("createUtterance() called from {} to {}", utteranceDTO.fromPersonId(), utteranceDTO.toPersonId());
        return UtteranceDTO.from(conversationRepository.save(utteranceDTO.toEntity()));
    }

}
