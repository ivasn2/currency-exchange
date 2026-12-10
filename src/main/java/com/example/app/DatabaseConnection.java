package com.example.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection("jdbc:sqlite:currencies.db");
        } catch (SQLException e) {
            throw new RuntimeException("Некорректное значение параметра", e);
        }
    }
}
