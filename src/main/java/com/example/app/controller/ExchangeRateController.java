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
import java.util.Optional;

@WebServlet("/exchangeRate/*")
public class ExchangeRateController extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Gson gson = new Gson();
        String pathInfo = req.getPathInfo();
        resp.setContentType("application/json; charset=UTF-8");

        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                resp.setStatus(400);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"Currency pair codes are missing in the address\"}");
                return;
            }

            String codeCurrency = pathInfo.replace("/", "").toUpperCase();
            if (codeCurrency.length() != 6) {
                resp.setStatus(400);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"The currency pair code must consist of exactly 6 characters\"}");
                return;
            }

            String baseCode = codeCurrency.substring(0, codeCurrency.length() / 2);
            String targetCode = codeCurrency.substring(codeCurrency.length() / 2);
            Optional<ExchangeRate> exchangeRate = ExchangeRateService.getByCodes(baseCode, targetCode);

            if (exchangeRate.isPresent()) {
                String json = gson.toJson(exchangeRate.get());
                resp.setStatus(200);
                PrintWriter out = resp.getWriter();
                out.print(json);
            } else {
                resp.setStatus(404);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"Exchange rate for the pair was not found\"}");
            }

        } catch (RuntimeException e) {
            resp.setStatus(500);
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"Database error\"}");
        }

    }
}
