package com.shop.controller;

import com.shop.service.StatisticsService;
import com.shop.service.impl.StatisticsServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/statistics")
public class StatisticsServlet extends HttpServlet {
    private final StatisticsService statisticsService = new StatisticsServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("statusList", statisticsService.getOrderCountByStatus());
        request.setAttribute("salesList", statisticsService.getProductSales());
        request.getRequestDispatcher("/statistics.jsp").forward(request, response);
    }
}
