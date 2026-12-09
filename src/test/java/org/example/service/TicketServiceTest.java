package org.example.service;

import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketServiceTest {

    private final TicketService ticketService = new TicketService();

    @Test
    void createTicketRejectsNullUser() {
        assertThrows(IllegalArgumentException.class,
                () -> ticketService.createTicket(
                        null, "Тест", "Описание", "OTHER", "LOW"));
    }

    @Test
    void createTicketRejectsSupportRole() {
        User user = new User(
                1L, "support@test.ru", "password", "SUPPORT", null);

        assertThrows(IllegalArgumentException.class,
                () -> ticketService.createTicket(
                        user, "Тест", "Описание", "OTHER", "LOW"));
    }

    @Test
    void createTicketRejectsEmptyTitle() {
        User user = new User(
                1L, "user@test.ru", "password", "USER", null);

        assertThrows(IllegalArgumentException.class,
                () -> ticketService.createTicket(
                        user, "", "Описание", "OTHER", "LOW"));
    }

    @Test
    void createTicketRejectsEmptyDescription() {
        User user = new User(
                1L, "user@test.ru", "password", "USER", null);

        assertThrows(IllegalArgumentException.class,
                () -> ticketService.createTicket(
                        user, "Тест", "", "OTHER", "LOW"));
    }

    @Test
    void getAllTicketsRejectsRegularUser() {
        User user = new User(
                1L, "user@test.ru", "password", "USER", null);

        assertThrows(IllegalArgumentException.class,
                () -> ticketService.getAllTickets(user));
    }
}
