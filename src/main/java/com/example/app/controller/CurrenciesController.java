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

@WebServlet("/currencies")
public class CurrenciesController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        Gson gson = new Gson();
        try {
            String json = gson.toJson(CurrencyService.getAll());
            resp.setStatus(200);
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.print(json);
        } catch (RuntimeException e) {
            resp.setStatus(500);
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"Database error\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Gson gson = new Gson();
        resp.setContentType("application/json; charset=UTF-8");
        String code = req.getParameter("code");
        String name = req.getParameter("name");
        String sign = req.getParameter("sign");
        try {
            if (isNullOrEmpty(code) || (isNullOrEmpty(name)) || (isNullOrEmpty(sign))) {

                Optional<Currency> currencyOptional = CurrencyService.save(code, name, sign);
                if (currencyOptional.isPresent()) {
                    String json = gson.toJson(currencyOptional.get());
                    resp.setStatus(201);
                    PrintWriter out = resp.getWriter();
                    out.print(json);
                }
            } else {
                resp.setStatus(400);
                PrintWriter out = resp.getWriter();
                out.println("{\"message\": \"Required form field is missing\"}");
            }
        } catch (IllegalArgumentException e) {
            resp.setStatus(409);
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"A currency with this code already exists\"}");
        } catch (Exception e) {
            resp.setStatus(500);
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"Database error\"}");
        }
    }

    private boolean isNullOrEmpty(String param) {
        return param == null || param.isEmpty();
    }
}
