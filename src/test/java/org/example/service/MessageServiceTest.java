package org.example.service;

import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MessageServiceTest {

    private final MessageService messageService = new MessageService();

    @Test
    void sendMessageRejectsNullUser() {
        assertThrows(IllegalArgumentException.class,
                () -> messageService.sendMessage(
                        null, 1L, "Тестовое сообщение"));
    }

    @Test
    void sendMessageRejectsInvalidTicketId() {
        User user = new User(
                1L, "user@test.ru", "password", "USER", null);

        assertThrows(IllegalArgumentException.class,
                () -> messageService.sendMessage(
                        user, 0L, "Тестовое сообщение"));
    }

    @Test
    void sendMessageRejectsEmptyContent() {
        User user = new User(
                1L, "user@test.ru", "password", "USER", null);

        assertThrows(IllegalArgumentException.class,
                () -> messageService.sendMessage(
                        user, 1L, ""));
    }

    @Test
    void getMessagesRejectsNullUser() {
        assertThrows(IllegalArgumentException.class,
                () -> messageService.getMessages(null, 1L));
    }
}
