package org.example.database;

import org.postgresql.Driver;

public class DatabaseDriverCheck {
    public static void main(String[] args) {
        Driver driver = new Driver();
        System.out.println("PostgreSQL JDBC Driver подключен!");
    }
}