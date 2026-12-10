package org.example.service;

import org.example.dao.HibernateTicketRepository;
import org.example.dao.HibernateUserRepository;
import org.example.dao.TicketRepository;
import org.example.dao.UserRepository;
import org.example.model.Ticket;
import org.example.model.TicketFactory;
import org.example.model.TicketStatus;
import org.example.model.User;

import java.util.List;

public class TicketService {

    private final TicketRepository ticketDAO;
    private final UserRepository userDAO;

    public TicketService() {
        this(
                new HibernateTicketRepository(),
                new HibernateUserRepository()
        );
    }

    public TicketService(
            TicketRepository ticketDAO,
            UserRepository userDAO
    ) {
        this.ticketDAO = ticketDAO;
        this.userDAO = userDAO;
    }

    public boolean createTicket(
            User user,
            String title,
            String description,
            String category,
            String priority
    ) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Пользователь не авторизован");
        }

        if (!"USER".equals(user.getRole())) {
            throw new IllegalArgumentException(
                    "Создавать заявки могут только пользователи"
            );
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Введите название заявки");
        }

        if (title.length() > 200) {
            throw new IllegalArgumentException(
                    "Название не должно превышать 200 символов"
            );
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Введите описание заявки");
        }

        if (!List.of("HARDWARE", "SOFTWARE", "NETWORK", "OTHER")
                .contains(category)) {
            throw new IllegalArgumentException("Некорректная категория заявки");
        }

        if (!List.of("LOW", "MEDIUM", "HIGH", "CRITICAL")
                .contains(priority)) {
            throw new IllegalArgumentException("Некорректный приоритет заявки");
        }

        Ticket ticket = TicketFactory.create(
                user.getId(),
                title.trim(),
                description.trim(),
                category,
                priority
        );

        if (!ticketDAO.save(ticket)) {
            throw new IllegalStateException("Не удалось создать заявку");
        }

        return true;
    }

    public List<Ticket> getMyTickets(User user) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Пользователь не авторизован");
        }

        if (!"USER".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticketDAO.findByCreatorId(user.getId());
    }

    public List<Ticket> getAllTickets(User user) {
        if (user == null || !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticketDAO.findAll();
    }

    public List<Ticket> getAssignedTickets(User user) {
        if (user == null || user.getId() == null ||
                !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticketDAO.findByAssigneeId(user.getId());
    }

    public Ticket getTicketById(User user, Long ticketId) {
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

        if ("USER".equals(user.getRole()) &&
                !ticket.getCreatorId().equals(user.getId())) {
            throw new IllegalArgumentException(
                    "У вас нет доступа к этой заявке"
            );
        }

        if (!"USER".equals(user.getRole()) &&
                !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticket;
    }

    public boolean assignSupport(User user, Long ticketId, Long supportId) {
        if (user == null || !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        if (ticketId == null || ticketId <= 0 ||
                supportId == null || supportId <= 0) {
            throw new IllegalArgumentException("Некорректный ID");
        }

        if (ticketDAO.findById(ticketId) == null) {
            throw new IllegalArgumentException("Заявка не найдена");
        }

        User support = userDAO.findById(supportId);

        if (support == null || !"SUPPORT".equals(support.getRole())) {
            throw new IllegalArgumentException(
                    "Сотрудник поддержки не найден"
            );
        }

        if (!ticketDAO.assignSupport(ticketId, supportId)) {
            throw new IllegalStateException("Не удалось назначить сотрудника");
        }

        return true;
    }

    public boolean updateStatus(User user, Long ticketId, String status) {
        if (user == null || !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        if (ticketId == null || ticketId <= 0) {
            throw new IllegalArgumentException("Некорректный ID заявки");
        }

        Ticket ticket = ticketDAO.findById(ticketId);

        if (ticket == null) {
            throw new IllegalArgumentException("Заявка не найдена");
        }

        TicketStatus newStatus = TicketStatus.fromString(status);
        ticket.changeStatus(newStatus);

        if (!ticketDAO.updateStatus(ticketId, ticket.getStatus())) {
            throw new IllegalStateException(
                    "Не удалось изменить статус заявки"
            );
        }

        return true;
    }
}
