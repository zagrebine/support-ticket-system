package org.example.dao;

import org.example.model.Ticket;
import java.util.List;

public interface TicketRepository {
    boolean save(Ticket ticket);
    Ticket findById(Long id);
    List<Ticket> findByCreatorId(Long creatorId);
    List<Ticket> findByAssigneeId(Long assigneeId);
    List<Ticket> findAll();
    boolean updateStatus(Long id, String status);
    boolean assignSupport(Long ticketId, Long supportId);
}