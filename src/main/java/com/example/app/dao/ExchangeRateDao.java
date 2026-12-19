package com.example.app.dao;

import com.example.app.DatabaseConnection;
import com.example.app.model.Currency;
import com.example.app.model.ExchangeRate;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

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
}
