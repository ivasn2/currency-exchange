package com.example.app.controller;

import com.example.app.model.Currency;
import com.example.app.service.CurrencyService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet("/currency/*")
public class CurrencyController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Gson gson = new Gson();
        String pathInfo = req.getPathInfo();

        try {

            if (pathInfo == null || pathInfo.equals("/")) {
                resp.setStatus(400);
                resp.setContentType("application/json; charset=UTF-8");
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"The currency code is missing from the address\"}");
            } else {
                String codeCurrency = pathInfo.replace("/", "");

                Optional<Currency> currency = CurrencyService.getByCode(codeCurrency);
                if (currency.isPresent()) {
                    String json = gson.toJson(currency.get());
                    resp.setStatus(200);
                    resp.setContentType("application/json; charset=UTF-8");
                    PrintWriter out = resp.getWriter();
                    out.print(json);
                } else {
                    resp.setStatus(404);
                    resp.setContentType("application/json; charset=UTF-8");
                    PrintWriter out = resp.getWriter();
                    out.println("{\"message\": \"Currency not found\"}");
                }
            }

        } catch (RuntimeException e) {
            resp.setStatus(500);
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"Database error\"}");
        }

    }
}
