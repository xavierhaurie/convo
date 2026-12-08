package com.convo.conversation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "conversations")
public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_utterance_id")
    private Long startUtteranceId;

    @Column(name = "from_person_id")
    private Long fromPersonId;

    @Column(name = "to_person_id")
    private Long toPersonId;

    @Column(name = "system_prompt")
    private String systemPrompt;

    @Column(name = "model_prompt")
    private String modelPrompt;

    public Conversation() {
    }

    public Conversation(
            Long startUtteranceId,
            String systemPrompt,
            String modelPrompt,
            Long fromPersonId,
            Long toPersonId) {
        this.startUtteranceId = startUtteranceId;
        this.systemPrompt = systemPrompt;
        this.modelPrompt = modelPrompt;
        this.fromPersonId = fromPersonId;
        this.toPersonId = toPersonId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStartUtteranceId() {
        return startUtteranceId;
    }

    public void setStartUtteranceId(Long startUtteranceId) {
        this.startUtteranceId = startUtteranceId;
    }

    public String getSystemPrompt() {
        return systemPrompt;
    }

    public void setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
    }

    public String getModelPrompt() {
        return modelPrompt;
    }

    public void setModelPrompt(String modelPrompt) {
        this.modelPrompt = modelPrompt;
    }

    public Long getFromPersonId() {
        return fromPersonId;
    }

    public void setFromPersonId(Long fromPersonId) {
        this.fromPersonId = fromPersonId;
    }

    public Long getToPersonId() {
        return toPersonId;
    }

    public void setToPersonId(Long toPersonId) {
        this.toPersonId = toPersonId;
    }
}
