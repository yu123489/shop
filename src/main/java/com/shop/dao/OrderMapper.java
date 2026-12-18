package com.shop.dao;

import com.shop.entity.Order;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface OrderMapper {
    // 查询某个用户的全部订单（普通用户用）
    List<Order> selectByUserId(Integer userId);

    // 查询全部订单（管理员用）
    List<Order> selectAll();

    // 根据订单id查询订单
    Order selectById(Integer id);

    // 新增订单，返回自增主键
    int insert(Order order);

    // 修改订单状态
    int updateStatus(@Param("id") Integer id, @Param("status") String status);

    // 下单时查询商品单价
    BigDecimal selectProductPrice(Integer productId);

    // 下单时扣减库存，库存不足时返回0
    int decreaseStock(@Param("productId") Integer productId, @Param("quantity") Integer quantity);
}
