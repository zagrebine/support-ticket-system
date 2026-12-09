package org.example.service;

import org.example.dao.MessageDAO;
import org.example.dao.TicketDAO;
import org.example.model.Message;
import org.example.model.Ticket;
import org.example.model.User;

import java.util.List;

public class MessageService {

    private final MessageDAO messageDAO;
    private final TicketDAO ticketDAO;

    public MessageService() {
        this.messageDAO = new MessageDAO();
        this.ticketDAO = new TicketDAO();
    }

    // Отправка сообщения
    public boolean sendMessage(User user, Long ticketId, String content) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Пользователь не авторизован");
        }

        if (ticketId == null || ticketId <= 0) {
            throw new IllegalArgumentException("Некорректный ID заявки");
        }

        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Введите текст сообщения");
        }

        Ticket ticket = ticketDAO.findById(ticketId);

        if (ticket == null) {
            throw new IllegalArgumentException("Заявка не найдена");
        }

        if ("USER".equals(user.getRole())) {
            if (!ticket.getCreatorId().equals(user.getId())) {
                throw new IllegalArgumentException("У вас нет доступа к этой заявке");
            }
        } else if ("SUPPORT".equals(user.getRole())) {
            if (ticket.getAssigneeId() == null ||
                    !ticket.getAssigneeId().equals(user.getId())) {
                throw new IllegalArgumentException("Вы не назначены на эту заявку");
            }
        } else {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        Message message = new Message(
                ticketId,
                user.getId(),
                content.trim()
        );

        if (!messageDAO.save(message)) {
            throw new IllegalStateException("Не удалось отправить сообщение");
        }

        return true;
    }

    // Получение истории сообщений
    public List<Message> getMessages(User user, Long ticketId) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Пользователь не авторизован");
        }

        if (ticketId == null || ticketId <= 0) {
            throw new IllegalArgumentException("Некорректный ID заявки");
        }

        Ticket ticket = ticketDAO.findById(ticketId);

        if (ticket == null) {
            throw new IllegalArgumentException("Заявка не найдена");
        }

        if ("USER".equals(user.getRole())) {
            if (!ticket.getCreatorId().equals(user.getId())) {
                throw new IllegalArgumentException("У вас нет доступа к этой заявке");
            }
        } else if ("SUPPORT".equals(user.getRole())) {
            if (ticket.getAssigneeId() == null ||
                    !ticket.getAssigneeId().equals(user.getId())) {
                throw new IllegalArgumentException("Вы не назначены на эту заявку");
            }
        } else {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return messageDAO.findByTicketId(ticketId);
    }
}
