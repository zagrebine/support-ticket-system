package org.example.model;

public class TicketFactory {

    public static Ticket create(Long creatorId, String title, String description, String category, String priority) {
        return new Ticket(
                creatorId,
                null,
                title,
                description,
                category,
                priority
        );
    }
}