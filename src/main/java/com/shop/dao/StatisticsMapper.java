package com.shop.dao;

import java.util.List;
import java.util.Map;

public interface StatisticsMapper {
    /** 各状态订单数量：[{name:中文状态, cnt:数量}] */
    List<Map<String, Object>> selectOrderCountByStatus();

    /** 商品销量 Top10：[{name:商品名, total:销量}] */
    List<Map<String, Object>> selectProductSales();
}
