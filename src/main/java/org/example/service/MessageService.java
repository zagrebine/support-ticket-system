package org.example.service;

import org.example.dao.HibernateMessageRepository;
import org.example.dao.HibernateTicketRepository;
import org.example.dao.MessageRepository;
import org.example.dao.TicketRepository;
import org.example.model.Message;
import org.example.model.Ticket;
import org.example.model.User;

import java.util.List;

public class MessageService {

    private final MessageRepository messageDAO;
    private final TicketRepository ticketDAO;

    public MessageService() {
        this(
                new HibernateMessageRepository(),
                new HibernateTicketRepository()
        );
    }

    public MessageService(
            MessageRepository messageDAO,
            TicketRepository ticketDAO
    ) {
        this.messageDAO = messageDAO;
        this.ticketDAO = ticketDAO;
    }

    public boolean sendMessage(User user, Long ticketId, String content) {
        validateUser(user);
        validateTicketId(ticketId);

        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Введите текст сообщения");
        }

        getAccessibleTicket(user, ticketId);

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

    public List<Message> getMessages(User user, Long ticketId) {
        validateUser(user);
        validateTicketId(ticketId);

        getAccessibleTicket(user, ticketId);

        return messageDAO.findByTicketId(ticketId);
    }

    private void validateUser(User user) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Пользователь не авторизован");
        }
    }

    private void validateTicketId(Long ticketId) {
        if (ticketId == null || ticketId <= 0) {
            throw new IllegalArgumentException("Некорректный ID заявки");
        }
    }

    private Ticket getAccessibleTicket(User user, Long ticketId) {
        Ticket ticket = ticketDAO.findById(ticketId);

        if (ticket == null) {
            throw new IllegalArgumentException("Заявка не найдена");
        }

        if ("USER".equals(user.getRole())) {
            if (!ticket.getCreatorId().equals(user.getId())) {
                throw new IllegalArgumentException(
                        "У вас нет доступа к этой заявке"
                );
            }
        } else if ("SUPPORT".equals(user.getRole())) {
            if (ticket.getAssigneeId() == null ||
                    !ticket.getAssigneeId().equals(user.getId())) {
                throw new IllegalArgumentException(
                        "Вы не назначены на эту заявку"
                );
            }
        } else {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticket;
    }
}
