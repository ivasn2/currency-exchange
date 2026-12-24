package com.example.app.dao;

import com.example.app.DatabaseConnection;
import com.example.app.model.Currency;
import com.example.app.model.ExchangeRate;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExchangeRateDao {
    public static List<ExchangeRate> findAll() {
        List<ExchangeRate> exchangeRates = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            String sql = """
                    SELECT er.ID, er.rate AS er_id,
                           bc.ID AS bc_id, bc.Code AS bc_code, bc.FullName AS bc_fullname, bc.Sign AS bc_sign,
                           tc.ID AS tc_id, tc.Code AS tc_code, tc.FullName AS tc_fullname, tc.Sign AS tc_sign
                    FROM ExchangeRates er
                    JOIN Currencies bc ON er.BaseCurrencyId = bc.ID
                    JOIN Currencies tc ON er.TargetCurrencyId = tc.ID
                    """;
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                Currency baseCurrency = new Currency(resultSet.getInt("bc_id"), resultSet.getString("bc_code"), resultSet.getString("bc_fullname"), resultSet.getString("bc_sign"));
                Currency targetCurrency = new Currency(resultSet.getInt("tc_id"), resultSet.getString("tc_code"), resultSet.getString("tc_fullname"), resultSet.getString("tc_sign"));
                exchangeRates.add(new ExchangeRate(resultSet.getInt("er_id"), baseCurrency, targetCurrency, resultSet.getBigDecimal("rate")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return exchangeRates;
    }

    public static Optional<ExchangeRate> findByCodes(String baseCurrencyCode, String targetCurrencyCode) {

        String sql = """
                    SELECT er.ID AS er_id, er.rate,
                           bc.ID AS bc_id, bc.Code AS bc_code, bc.FullName AS bc_fullname, bc.Sign AS bc_sign,
                           tc.ID AS tc_id, tc.Code AS tc_code, tc.FullName AS tc_fullname, tc.Sign AS tc_sign
                    FROM ExchangeRates er
                    JOIN Currencies bc ON er.BaseCurrencyId = bc.ID
                    JOIN Currencies tc ON er.TargetCurrencyId = tc.ID
                    WHERE bc.Code = ? AND tc.Code = ?
                    """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, baseCurrencyCode.toUpperCase());
            statement.setString(2, targetCurrencyCode.toUpperCase());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Currency baseCurrency = new Currency(resultSet.getInt("bc_id"), resultSet.getString("bc_code"), resultSet.getString("bc_fullname"), resultSet.getString("bc_sign"));
                    Currency targetCurrency = new Currency(resultSet.getInt("tc_id"), resultSet.getString("tc_code"), resultSet.getString("tc_fullname"), resultSet.getString("tc_sign"));
                    return Optional.of(new ExchangeRate(resultSet.getInt("er_id"), baseCurrency, targetCurrency, resultSet.getBigDecimal("rate")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    public static Optional<ExchangeRate> save(ExchangeRate exchangeRate) {
        String sql = "INSERT INTO ExchangeRates (BaseCurrencyId, TargetCurrencyId, Rate) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, exchangeRate.getBaseCurrency().getId());
            statement.setInt(2, exchangeRate.getTargetCurrency().getId());
            statement.setBigDecimal(3, exchangeRate.getRate());

            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    return Optional.of(new ExchangeRate(id, exchangeRate.getBaseCurrency(), exchangeRate.getTargetCurrency(), exchangeRate.getRate()));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }
}
