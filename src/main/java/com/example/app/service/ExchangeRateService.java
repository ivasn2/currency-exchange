package com.example.app.service;

import com.example.app.dao.ExchangeRateDao;
import com.example.app.model.ExchangeRate;

import java.util.List;

public class ExchangeRateService {
    public static List<ExchangeRate> getAll() {
        return ExchangeRateDao.findAll();
    }
}
