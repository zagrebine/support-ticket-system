package org.example.dao;

import org.example.model.Ticket;
import java.util.List;

public class TicketDAOAdapter implements TicketRepository {
    private final TicketDAO ticketDAO;

    public TicketDAOAdapter() {
        this.ticketDAO = new TicketDAO();
    }

    @Override
    public boolean save(Ticket ticket) {
        return ticketDAO.save(ticket);
    }

    @Override
    public Ticket findById(Long id) {
        return ticketDAO.findById(id);
    }

    @Override
    public List<Ticket> findByCreatorId(Long creatorId) {
        return ticketDAO.findByCreatorId(creatorId);
    }

    @Override
    public List<Ticket> findByAssigneeId(Long assigneeId) {
        return ticketDAO.findByAssigneeId(assigneeId);
    }

    @Override
    public List<Ticket> findAll() {
        return ticketDAO.findAll();
    }

    @Override
    public boolean updateStatus(Long id, String status) {
        return ticketDAO.updateStatus(id, status);
    }

    @Override
    public boolean assignSupport(Long ticketId, Long supportId) {
        return ticketDAO.assignSupport(ticketId, supportId);
    }
}