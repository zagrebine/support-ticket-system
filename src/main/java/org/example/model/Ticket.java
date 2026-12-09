package org.example.model;

import java.time.LocalDateTime;

public class Ticket{
    private final Long id;
    private final Long creatorId;
    private final Long assigneeId;
    private final String title;
    private final String description;
    private final String category;
    private final String priority;
    private final String status;
    private final LocalDateTime createdAt;

    // Конструктор для создания новой заявки
    public Ticket(Long creatorId, Long assigneeId, String title, String description, String category, String priority){
        this.id = null;
        this.creatorId = creatorId;
        this.assigneeId = assigneeId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = "OPEN";
        this.createdAt = null;
    }

    // Конструктор для получения заявки из БД
    public Ticket(Long id, Long creatorId, Long assigneeId, String title, String description, String category, String priority, String status, LocalDateTime createdAt){
        this.id = id;
        this.creatorId = creatorId;
        this.assigneeId = assigneeId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString(){
        return "Ticket{" +
                "id=" + id +
                ", creatorId=" + creatorId +
                ", assigneeId=" + assigneeId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", priority='" + priority + '\'' +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
