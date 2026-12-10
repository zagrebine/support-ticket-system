package org.example.dao;

import org.example.database.DatabaseConnection;
import org.example.model.User;

import java.sql.*;

public class UserDAO implements UserRepository{

    public boolean save(User user){
        String sql = """
                INSERT INTO users (email, password_hash, role)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)){

            statement.setString(1, user.getEmail());
            statement.setString(2, user.getPasswordHash());
            statement.setString(3, user.getRole());

            return statement.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println("Ошибка сохранения пользователя: " + e.getMessage());
            return false;
        }
    }

    public User findByEmail(String email){
        String sql = """
                SELECT id, email, password_hash, role, created_at
                FROM users
                WHERE email = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return new User(
                            resultSet.getLong("id"),
                            resultSet.getString("email"),
                            resultSet.getString("password_hash"),
                            resultSet.getString("role"),
                            resultSet.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка поиска пользователя: " + e.getMessage());
        }

        return null;
    }

    public boolean existsByEmail(String email) {
        String sql = """
                SELECT EXISTS(
                    SELECT 1 FROM users WHERE email = ?
                )
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getBoolean(1);
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка проверки email: " + e.getMessage());
        }

        return false;
    }

    public User findById(Long id) {
        String sql = """
            SELECT id, email, password_hash, role, created_at
            FROM users
            WHERE id = ?
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new User(
                            resultSet.getLong("id"),
                            resultSet.getString("email"),
                            resultSet.getString("password_hash"),
                            resultSet.getString("role"),
                            resultSet.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка поиска пользователя по ID: " + e.getMessage());
        }

        return null;
    }

}
