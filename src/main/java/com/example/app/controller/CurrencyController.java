package com.example.app.controller;

import com.example.app.service.CurrencyService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/currency/*")
public class CurrencyController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Gson gson = new Gson();
        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(400);
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.println("{\"message\": \"The currency code is missing from the address\"}");
        } else {
            String codeCurrency = pathInfo.replace("/", "");

            boolean contains = CurrencyService.getAll().contains(codeCurrency);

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
    }
}
