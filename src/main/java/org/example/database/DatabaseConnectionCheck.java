package org.example.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseConnectionCheck {

    public static void main(String[] args) {

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT current_database()")) {

            if (resultSet.next()) {
                System.out.println("Подключение успешно!");
                System.out.println("База данных: " + resultSet.getString(1));
            }

        } catch (Exception e) {
            System.out.println("Ошибка подключения:");
            e.printStackTrace();
        }
    }
}