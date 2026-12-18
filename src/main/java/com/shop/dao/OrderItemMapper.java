package com.shop.dao;

import com.shop.entity.OrderItem;

import java.util.List;

public interface OrderItemMapper {
    // 根据订单id查询明细（联表带出商品名称）
    List<OrderItem> selectByOrderId(Integer orderId);

    // 批量新增订单明细
    int insertBatch(List<OrderItem> list);
}
