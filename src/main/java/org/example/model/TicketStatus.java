package org.example.model;

public enum TicketStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED;

    public static TicketStatus fromString(String status) {
        try {
            return TicketStatus.valueOf(status.trim().toUpperCase());
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("Некорректный статус заявки");
        }
    }
}
