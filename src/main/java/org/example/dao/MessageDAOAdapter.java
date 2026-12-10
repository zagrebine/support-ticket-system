package org.example.dao;

import org.example.model.Message;
import java.util.List;

public class MessageDAOAdapter implements MessageRepository {

    private final MessageDAO messageDAO;

    public MessageDAOAdapter() {
        this.messageDAO = new MessageDAO();
    }

    @Override
    public boolean save(Message message) {
        return messageDAO.save(message);
    }

    @Override
    public List<Message> findByTicketId(Long ticketId) {
        return messageDAO.findByTicketId(ticketId);
    }

    @Override
    public boolean delete(Long messageId) {
        return messageDAO.delete(messageId);
    }
}