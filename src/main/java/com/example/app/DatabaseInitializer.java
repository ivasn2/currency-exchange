package com.example.app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {
        StringBuilder stringBuilder = new StringBuilder();

        InputStream inputStream = DatabaseInitializer.class.getResourceAsStream("/schema.sql");

        if (inputStream == null) {
            throw new RuntimeException("schema.sql not found in classpath");
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
             Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {

            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
            String[] sqlCommands = stringBuilder.toString().split(";");

            for (String sqlCommand : sqlCommands) {
                boolean isEmpty = sqlCommand.isBlank();
                if (isEmpty) {
                    continue;
                }
                statement.execute(sqlCommand);
            }

        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
