package org.example.model;

import java.time.LocalDateTime;

public class User {
    private final Long id;
    private final String email;
    private final String passwordHash;
    private final String role;
    private final LocalDateTime createdAt;

    // Конструктор для нового пользователя
    public User(String email, String passwordHash, String role) {
        this.id = null;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = null;
    }

    // Конструктор для пользователя из БД
    public User(Long id, String email, String passwordHash, String role, LocalDateTime createdAt) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
