package com.example.app.service;

import com.example.app.model.Currency;
import com.example.app.dao.CurrencyDao;

import java.util.List;

public class CurrencyService {
    public static List<Currency> getAll() {
        return CurrencyDao.findAll();
    }
}
