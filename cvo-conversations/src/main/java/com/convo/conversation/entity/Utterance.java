package com.convo.conversation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "utterances")
public class Utterance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "reply_to_id")
    private Long replyToId;
    @Column(name = "content")
    private String content;
    @Column(name = "from_person_id")
    private Long fromPersonId;
    @Column(name = "to_person_id")
    private Long toPersonId;
    @Column(name = "conversation_id")
    private Long conversationId;
    @Column(name = "role")
    private String role;
    @Column(name = "position")
    private Integer position;

    public Utterance() {
    }

    public Utterance(
            Long replyToId,
            String content,
            Long fromPersonId,
            Long toPersonId,
            Long conversationId,
            String role,
            Integer position
            ) {
        this.replyToId = replyToId;
        this.content = content;
        this.fromPersonId = fromPersonId;
        this.toPersonId = toPersonId;
        this.conversationId = conversationId;
        this.role = role;
        this.position = position;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getReplyToId() {
        return replyToId;
    }

    public void setReplyToId(Long replyToId) {
        this.replyToId = replyToId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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

    public Long getConversationId() {
        return conversationId;
    }

    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}
