package com.example.app.service;

import com.example.app.model.Currency;
import com.example.app.dao.CurrencyDao;

import java.util.List;
import java.util.Optional;

public class CurrencyService {

    public static List<Currency> getAll() {
        return CurrencyDao.findAll();
    }

    public static Optional<Currency> getByCode(String code) {
        return CurrencyDao.findByCode(code);
    }

    public static Optional<Currency> save(String code, String name, String sign) {
        if (CurrencyDao.findByCode(code).isEmpty()) {
            return CurrencyDao.save(new Currency(code, name, sign));
        }
        throw new IllegalArgumentException("A currency with this code already exists");
    }
}
