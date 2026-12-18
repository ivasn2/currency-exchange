
package com.example.app;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;


public class DatabaseConnection {

    private static final Path DATABASE_PATH =
            Path.of(System.getProperty("user.home"),
                    "currency-exchange",
                    "currencies.db");

    public static Connection getConnection() {
        try {
            Class.forName("org.sqlite.JDBC");

            Files.createDirectories(DATABASE_PATH.getParent());

            String url = "jdbc:sqlite:" + DATABASE_PATH;

            return DriverManager.getConnection(url);

        } catch (Exception e) {
            throw new RuntimeException("Database connection error", e);
        }
    }
}
