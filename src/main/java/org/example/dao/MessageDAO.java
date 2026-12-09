package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.Message;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public boolean save(Message message) {
        String sql = """
                INSERT INTO public.messages (ticket_id, author_id, content)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, message.getTicketId());
            statement.setLong(2, message.getAuthorId());
            statement.setString(3, message.getContent());

            return statement.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println("Ошибка отправки сообщения: " + e.getMessage());
            return false;
        }
    }

    public List<Message> findByTicketId(Long ticketId) {
        String sql = """
                SELECT id, ticket_id, author_id, content, created_at
                FROM public.messages
                WHERE ticket_id = ?
                ORDER BY created_at ASC
                """;

        List<Message> messages = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, ticketId);

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    messages.add(new Message(
                            rs.getLong("id"),
                            rs.getLong("ticket_id"),
                            rs.getLong("author_id"),
                            rs.getString("content"),
                            rs.getTimestamp("created_at").toLocalDateTime()
                    ));
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка получения сообщений: " + e.getMessage());
        }

        return messages;
    }

    public boolean delete(Long messageId){
        String sql = """
                DELETE FROM public.messages
                WHERE id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, messageId);

            return statement.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println("Ошибка удаления сообщения: " + e.getMessage());
            return false;
        }
    }
}
