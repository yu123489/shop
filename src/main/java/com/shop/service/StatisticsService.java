package com.shop.service;

import java.util.List;
import java.util.Map;

public interface StatisticsService {
    List<Map<String, Object>> getOrderCountByStatus();

    List<Map<String, Object>> getProductSales();
}
