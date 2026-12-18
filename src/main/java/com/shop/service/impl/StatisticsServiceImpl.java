package com.shop.service.impl;

import com.shop.dao.StatisticsMapper;
import com.shop.service.StatisticsService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;
import java.util.Map;

public class StatisticsServiceImpl implements StatisticsService {

    @Override
    public List<Map<String, Object>> getOrderCountByStatus() {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(StatisticsMapper.class).selectOrderCountByStatus();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<Map<String, Object>> getProductSales() {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(StatisticsMapper.class).selectProductSales();
        } finally {
            if (session != null) session.close();
        }
    }
}
