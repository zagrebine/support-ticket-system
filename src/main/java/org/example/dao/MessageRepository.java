package org.example.dao;

import org.example.model.Message;
import java.util.List;

public interface MessageRepository {
    boolean save(Message message);
    List<Message> findByTicketId(Long ticketId);
    boolean delete(Long messageId);
}