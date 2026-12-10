package org.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticket_id", nullable = false)
    private Long ticketId;

    @Column(name = "author_id", nullable = false)
    private Long authorId;

    @Column(name = "content", nullable = false)
    private String content;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    protected Message() {
    }

    public Message(Long ticketId, Long authorId, String content) {
        this.ticketId = ticketId;
        this.authorId = authorId;
        this.content = content;
    }

    public Message(Long id, Long ticketId, Long authorId,
                   String content, LocalDateTime createdAt) {
        this.id = id;
        this.ticketId = ticketId;
        this.authorId = authorId;
        this.content = content;
        this.createdAt = createdAt == null
                ? null
                : createdAt.atZone(ZoneId.systemDefault()).toOffsetDateTime();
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
        return createdAt == null ? null : createdAt.toLocalDateTime();
    }

    public OffsetDateTime getCreatedAtOffset() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", ticketId=" + ticketId +
                ", authorId=" + authorId +
                ", content='" + content + '\'' +
                ", createdAt=" + getCreatedAt() +
                '}';
    }
}
