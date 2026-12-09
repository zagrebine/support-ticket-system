package org.example.model;

import java.time.LocalDateTime;

public class Message {
    private final Long id;
    private final Long ticketId;
    private final Long authorId;
    private final String content;
    private final LocalDateTime createdAt;

    // Конструктор для создания нового сообщения
    public Message(Long ticketId, Long authorId, String content){
        this.id = null;
        this.ticketId = ticketId;
        this.authorId = authorId;
        this.content = content;
        this.createdAt = null;
    }

    // Конструктор для получения сообщения из БД
    public Message(Long id, Long ticketId, Long authorId, String content, LocalDateTime createdAt){
        this.id = id;
        this.ticketId = ticketId;
        this.authorId = authorId;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getTicketId() {
        return ticketId;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", ticketId=" + ticketId +
                ", authorId=" + authorId +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
