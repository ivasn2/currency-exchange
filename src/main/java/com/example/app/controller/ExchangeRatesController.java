package com.example.app.controller;

import com.example.app.model.ExchangeRate;
import com.example.app.service.ExchangeRateService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Optional;

@WebServlet("/exchangeRates")
public class ExchangeRatesController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Gson gson = new Gson();
        resp.setContentType("application/json; charset=UTF-8");
        try {
            String json = gson.toJson(ExchangeRateService.getAll());
            resp.setStatus(200);
            PrintWriter out = resp.getWriter();
            out.print(json);
        } catch (RuntimeException e) {
            resp.setStatus(500);
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"Database error\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Gson gson = new Gson();
        resp.setContentType("application/json; charset=UTF-8");
        String baseCode = req.getParameter("baseCurrencyCode");
        String targetCode = req.getParameter("targetCurrencyCode");
        String rateParam = req.getParameter("rate");
        try {
            if (isNullOrEmpty(baseCode) || isNullOrEmpty(targetCode) || isNullOrEmpty(rateParam)) {
                resp.setStatus(400);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"A required form field is missing\"}");
                return;
            }
            if (baseCode.equalsIgnoreCase(targetCode)) {
                resp.setStatus(400);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"Base currency matches target currency\"}");
                return;
            }

            BigDecimal rate = new BigDecimal(rateParam);

            if (rate.compareTo(BigDecimal.ZERO) <= 0) {
                resp.setStatus(400);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"Rate is not a positive number\"}");
                return;
            }

            Optional<ExchangeRate> savedRate = ExchangeRateService.save(baseCode, targetCode, rate);
            if (savedRate.isPresent()) {
                String json = gson.toJson(savedRate.get());
                resp.setStatus(201);
                PrintWriter out = resp.getWriter();
                out.print(json);
            } else {
                resp.setStatus(500);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"Failed to save exchange rates\"}");
            }


        } catch (NoSuchElementException e) {
            resp.setStatus(404);
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"One (or both) of the currencies in the currency pair does not exist in the database.\"}");
        } catch (IllegalStateException e) {
            resp.setStatus(409);
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"A currency pair with this code already exists\"}");
        } catch (NumberFormatException e) {
            resp.setStatus(400);
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"Invalid rate format\"}");
        } catch (RuntimeException e) {
            resp.setStatus(500);
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"Database error\"}");
        }
    }

    private boolean isNullOrEmpty(String param) {
        return param == null || param.isEmpty();
    }
}
