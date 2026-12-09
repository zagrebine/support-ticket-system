package org.example.service;

import org.example.dao.TicketDAO;
import org.example.dao.UserDAO;
import org.example.model.Ticket;
import org.example.model.User;

import java.util.List;

public class TicketService {

    private final TicketDAO ticketDAO;
    private final UserDAO userDAO;

    public TicketService() {
        this.ticketDAO = new TicketDAO();
        this.userDAO = new UserDAO();
    }

    // Создание заявки
    public boolean createTicket(User user, String title, String description,
                                String category, String priority) {

        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Пользователь не авторизован");
        }

        if (!"USER".equals(user.getRole())) {
            throw new IllegalArgumentException("Создавать заявки могут только пользователи");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Введите название заявки");
        }

        if (title.length() > 200) {
            throw new IllegalArgumentException("Название не должно превышать 200 символов");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Введите описание заявки");
        }

        if (!List.of("HARDWARE", "SOFTWARE", "NETWORK", "OTHER").contains(category)) {
            throw new IllegalArgumentException("Некорректная категория заявки");
        }

        if (!List.of("LOW", "MEDIUM", "HIGH", "CRITICAL").contains(priority)) {
            throw new IllegalArgumentException("Некорректный приоритет заявки");
        }

        Ticket ticket = new Ticket(
                user.getId(),
                null,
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

    // Получение заявок пользователя
    public List<Ticket> getMyTickets(User user) {
        if (user == null || user.getId() == null) {
            throw new IllegalArgumentException("Пользователь не авторизован");
        }

        if (!"USER".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticketDAO.findByCreatorId(user.getId());
    }

    // Получение всех заявок
    public List<Ticket> getAllTickets(User user) {
        if (user == null || !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticketDAO.findAll();
    }

    // Получение заявок, назначенных сотруднику
    public List<Ticket> getAssignedTickets(User user) {
        if (user == null || user.getId() == null ||
                !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticketDAO.findByAssigneeId(user.getId());
    }

    // Поиск заявки по ID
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
            throw new IllegalArgumentException("У вас нет доступа к этой заявке");
        }

        if (!"USER".equals(user.getRole()) &&
                !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        return ticket;
    }

    // Назначение сотрудника на заявку
    public boolean assignSupport(User user, Long ticketId, Long supportId) {
        if (user == null || !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        if (ticketDAO.findById(ticketId) == null) {
            throw new IllegalArgumentException("Заявка не найдена");
        }

        User support = userDAO.findById(supportId);

        if (support == null || !"SUPPORT".equals(support.getRole())) {
            throw new IllegalArgumentException("Сотрудник поддержки не найден");
        }

        if (!ticketDAO.assignSupport(ticketId, supportId)) {
            throw new IllegalStateException("Не удалось назначить сотрудника");
        }

        return true;
    }

    // Изменение статуса заявки
    public boolean updateStatus(User user, Long ticketId, String status) {
        if (user == null || !"SUPPORT".equals(user.getRole())) {
            throw new IllegalArgumentException("Недостаточно прав");
        }

        if (ticketDAO.findById(ticketId) == null) {
            throw new IllegalArgumentException("Заявка не найдена");
        }

        if (!List.of("OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED").contains(status)) {
            throw new IllegalArgumentException("Некорректный статус заявки");
        }

        if (!ticketDAO.updateStatus(ticketId, status)) {
            throw new IllegalStateException("Не удалось изменить статус заявки");
        }

        return true;
    }
}
