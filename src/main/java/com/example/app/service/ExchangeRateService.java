package com.example.app.service;

import com.example.app.dao.ExchangeRateDao;
import com.example.app.model.Currency;
import com.example.app.model.ExchangeRate;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class ExchangeRateService {
    public static List<ExchangeRate> getAll() {
        return ExchangeRateDao.findAll();
    }

    public static Optional<ExchangeRate> getByCodes(String baseCurrencyCode, String targetCurrencyCode) {
        return ExchangeRateDao.findByCodes(baseCurrencyCode, targetCurrencyCode);
    }

    public static Optional<ExchangeRate> save(String baseCurrencyCode, String targetCurrencyCode, BigDecimal rate) {
        Optional<Currency> baseCurrency = CurrencyService.getByCode(baseCurrencyCode);
        Optional<Currency> targetCurrency = CurrencyService.getByCode(targetCurrencyCode);
        if (baseCurrency.isEmpty()) {
            throw new NoSuchElementException("Base currency not found");
        }
        if (targetCurrency.isEmpty()) {
            throw new NoSuchElementException("Target currency not found");
        }
        if (ExchangeRateDao.findByCodes(baseCurrencyCode, targetCurrencyCode).isPresent()) {
            throw new IllegalStateException("The pair already exists");
        }
        ExchangeRate exchangeRate = new ExchangeRate(baseCurrency.get(), targetCurrency.get(), rate);
        return ExchangeRateDao.save(exchangeRate);
    }
}
