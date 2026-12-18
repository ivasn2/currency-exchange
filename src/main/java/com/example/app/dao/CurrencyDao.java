package com.example.app.dao;

import com.example.app.model.Currency;
import com.example.app.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {
    public static List<Currency> findAll() {

        List<Currency> currencies = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement() ) {

            ResultSet resultSet = statement.executeQuery("SELECT * FROM Currencies");
            while (resultSet.next()) {
                currencies.add(new Currency(resultSet.getInt("ID"), resultSet.getString("Code"), resultSet.getString("FullName"), resultSet.getString("Sign")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return currencies;
    }
}
