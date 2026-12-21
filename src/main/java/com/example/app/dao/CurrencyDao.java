package com.example.app.dao;

import com.example.app.model.Currency;
import com.example.app.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CurrencyDao {

    public static List<Currency> findAll() {
        List<Currency> currencies = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery("SELECT * FROM Currencies");
            while (resultSet.next()) {
                currencies.add(new Currency(resultSet.getInt("ID"), resultSet.getString("Code"), resultSet.getString("FullName"), resultSet.getString("Sign")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return currencies;
    }

    public static Optional<Currency> findByCode(String code) {
        String sql = "SELECT * FROM Currencies WHERE Code = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, code.toUpperCase());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(new Currency(resultSet.getInt("ID"), resultSet.getString("Code"), resultSet.getString("FullName"), resultSet.getString("Sign")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }
}
