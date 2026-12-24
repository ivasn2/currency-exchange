package com.example.app.service;

import com.example.app.dao.ExchangeRateDao;
import com.example.app.model.ExchangeRate;

import java.util.List;
import java.util.Optional;

public class ExchangeRateService {
    public static List<ExchangeRate> getAll() {
        return ExchangeRateDao.findAll();
    }

    public static Optional<ExchangeRate> getByCodes(String baseCurrencyCode, String targetCurrencyCode) {
        return ExchangeRateDao.findByCodes(baseCurrencyCode, targetCurrencyCode);
    }
}
