package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Ticket;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public boolean save(Ticket ticket) {
        String sql = """
                INSERT INTO public.tickets
                (creator_id, assignee_id, title, description, category, priority)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, ticket.getCreatorId());

            if (ticket.getAssigneeId() != null) {
                statement.setLong(2, ticket.getAssigneeId());
            } else {
                statement.setNull(2, Types.BIGINT);
            }

            statement.setString(3, ticket.getTitle());
            statement.setString(4, ticket.getDescription());
            statement.setString(5, ticket.getCategory());
            statement.setString(6, ticket.getPriority());

            return statement.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println("Ошибка создания заявки: " + e.getMessage());
            return false;
        }
    }

    public Ticket findById(Long id) {
        String sql = "SELECT * FROM public.tickets WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return mapTicket(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка поиска заявки: " + e.getMessage());
        }

        return null;
    }

    public List<Ticket> findByCreatorId(Long creatorId) {
        String sql = """
                SELECT * FROM public.tickets
                WHERE creator_id = ?
                ORDER BY created_at DESC
                """;

        List<Ticket> tickets = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, creatorId);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    tickets.add(mapTicket(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка получения заявок пользователя: " + e.getMessage());
        }

        return tickets;
    }

    public List<Ticket> findByAssigneeId(Long assigneeId) {
        String sql = """
                SELECT * FROM public.tickets
                WHERE assignee_id = ?
                ORDER BY created_at DESC
                """;

        List<Ticket> tickets = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, assigneeId);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    tickets.add(mapTicket(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка получения заявок сотрудника: " + e.getMessage());
        }

        return tickets;
    }

    public List<Ticket> findAll() {
        String sql = """
                SELECT * FROM public.tickets
                ORDER BY created_at DESC
                """;

        List<Ticket> tickets = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                tickets.add(mapTicket(rs));
            }

        } catch (SQLException e) {
            System.err.println("Ошибка получения заявок: " + e.getMessage());
        }

        return tickets;
    }

    public boolean updateStatus(Long ticketId, String status) {
        String sql = """
                UPDATE public.tickets
                SET status = ?
                WHERE id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status);
            statement.setLong(2, ticketId);

            return statement.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println("Ошибка изменения статуса: " + e.getMessage());
            return false;
        }
    }

    public boolean assignSupport(Long ticketId, Long supportId) {
        String sql = """
                UPDATE public.tickets
                SET assignee_id = ?
                WHERE id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, supportId);
            statement.setLong(2, ticketId);

            return statement.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println("Ошибка назначения сотрудника: " + e.getMessage());
            return false;
        }
    }

    private Ticket mapTicket(ResultSet rs) throws SQLException {
        long assigneeValue = rs.getLong("assignee_id");
        Long assigneeId = rs.wasNull() ? null : assigneeValue;

        return new Ticket(
                rs.getLong("id"),
                rs.getLong("creator_id"),
                assigneeId,
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("category"),
                rs.getString("priority"),
                rs.getString("status"),
                rs.getTimestamp("created_at").toLocalDateTime()
        );
    }
}
