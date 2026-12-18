package com.shop.service;

import com.shop.entity.Order;
import com.shop.entity.OrderItem;

import java.util.List;

public interface OrderService {
    // 下单：生成订单和明细，扣减库存
    boolean createOrder(Integer userId, Integer productId, Integer quantity);

    // 查询某个用户的订单
    List<Order> getOrdersByUser(Integer userId);

    // 查询全部订单
    List<Order> getAllOrders();

    // 根据id查询订单
    Order getOrderById(Integer id);

    // 查询订单明细
    List<OrderItem> getOrderItems(Integer orderId);

    // 修改订单状态
    boolean updateStatus(Integer orderId, String status);

    String createOrderFromCart(Integer userId);

}
