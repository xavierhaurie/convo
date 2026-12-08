package com.convo.conversation.service;

import com.convo.conversation.dto.ConversationDTO;
import com.convo.conversation.entity.Conversation;
import com.convo.conversation.repository.ConversationRepository;
import com.convo.conversation.dto.PersonDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ConversationService {

    private final Logger logger = LoggerFactory.getLogger(ConversationService.class);
    private final RestClient personClient;

    private final ConversationRepository conversationRepository;
    private final String conversationModel;

    // set environment variable GATEWAY_CVO_PERSON_SERVICE_URL to the URL of the cvo-persons microservice
    // set environment variable CONVERSATION_MODEL to the conversation model
    public ConversationService(
            ConversationRepository conversationsRepository,
            @Value("${gateway.cvo.person.service.url}") String personServiceUrl,
            @Value("${conversation.model}") String conversationModel
    ) {
        this.conversationRepository = conversationsRepository;
        this.conversationModel = conversationModel;
        this.personClient = RestClient.builder()
                .baseUrl(personServiceUrl)
                .build();
    }

    public ConversationDTO getConversation(Long conversationId) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new IllegalArgumentException("Conversation not found with id " + conversationId));
        return ConversationDTO.from(conversation);
    }

    public List<ConversationDTO> getAllConversations() {
        List<Conversation> conversations = conversationRepository.findAll();
        return conversations.stream()
                .map(ConversationDTO::from)
                .toList();
    }

    public ConversationDTO createConversation(ConversationDTO conversationDTO){
            logger.info("createConversation() called from user {} to {}; conversation id = {}", conversationDTO.fromPersonId(), conversationDTO.toPersonId(), conversationDTO.id());

        Conversation conversation = conversationDTO.toEntity();

        PersonDTO fromPerson = getPerson(conversationDTO.fromPersonId());
        PersonDTO toPerson = getPerson(conversationDTO.toPersonId());

        String fromPersonBook = getPersonBook(fromPerson.id());
        String toPersonBook = getPersonBook(toPerson.id());
        String systemPrompt = "You are " + toPerson.name() + ", " + toPerson.description() + ". You are having a conversation with " + fromPerson.description() + " and you will give elaborate answers or replies to their questions, in accordance with your complete description as follows:  " + toPersonBook;
        String modelPrompt = conversationModel;
        conversationRepository.save(conversation);
        return ConversationDTO.from(conversation);
    }

    public PersonDTO getPerson(Long personId) {
        try {
            PersonDTO person = personClient.get()
                    .uri("/api/v1/persons/{personId}", personId)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .body(PersonDTO.class);
            if (person == null) {
                throw new IllegalStateException("Person-service returned no content for personId " + personId);
            }
            return person;
        } catch (HttpClientErrorException.NotFound e) {
            throw new IllegalArgumentException("Person not found with id " + personId, e);
        }
    }

    public String getPersonBook(Long personId) {
        try {
             String book = personClient.get()
                    .uri("/api/v1/persons/{personId}/book", personId)
                    .accept(MediaType.TEXT_PLAIN)
                    .retrieve()
                    .body(String.class);
            if (book == null) {
                throw new IllegalStateException("Person-service returned no content for personId " + personId);
            }
            return book;
        } catch (HttpClientErrorException.NotFound e) {
            throw new IllegalArgumentException("Book not found for person with id " + personId, e);
        }
    }
}
