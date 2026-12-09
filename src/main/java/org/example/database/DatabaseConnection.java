
package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5433/support_ticket_system";

    private static final String USER = "support_adm";

    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        if (PASSWORD == null || PASSWORD.isBlank()) {
            throw new SQLException("Не задан пароль базы данных DB_PASSWORD");
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
