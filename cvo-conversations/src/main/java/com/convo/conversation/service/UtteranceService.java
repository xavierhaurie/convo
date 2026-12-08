package com.convo.conversation.service;

import com.convo.conversation.dto.UtteranceDTO;
import com.convo.conversation.entity.Utterance;
import com.convo.conversation.repository.ConversationRepository;
import com.convo.conversation.repository.UtteranceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UtteranceService {

    private final Logger logger = LoggerFactory.getLogger(UtteranceService.class);

    private final UtteranceRepository utteranceRepository;

    public UtteranceService(
            ConversationRepository conversationsRepository,
            UtteranceRepository utteranceRepository) {
        this.utteranceRepository = utteranceRepository;
    }

    public UtteranceDTO getReply(Long replyId) {
        return utteranceRepository.findById(replyId)
                .map(UtteranceDTO::from)
                .orElseThrow(() -> new NoSuchElementException("Utterance not found: " + replyId));
    }

    public List<UtteranceDTO> getAllUtterances() {
        return utteranceRepository.findAll().stream()
                .map(UtteranceDTO::from)
                .toList();
    }

    public UtteranceDTO createUtterance(UtteranceDTO utteranceDTO) {
        logger.info("createUtterance() called from user {} to {}; conversation id = {}", utteranceDTO.fromPersonId(), utteranceDTO.toPersonId(), utteranceDTO.conversationId());
        Utterance utterance = utteranceDTO.toEntity();
        utteranceRepository.save(utterance);
        return UtteranceDTO.from(utterance);
    }

}
