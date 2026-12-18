package com.shop.service.impl;

import com.shop.dao.OrderItemMapper;
import com.shop.dao.OrderMapper;
import com.shop.entity.Order;
import com.shop.entity.OrderItem;
import com.shop.service.OrderService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    @Override
    public boolean createOrder(Integer userId, Integer productId, Integer quantity) {
        if (userId == null || productId == null || quantity == null || quantity <= 0) {
            return false;
        }
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);   // 关闭自动提交，使用事务
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

            // 1. 查询商品单价
            BigDecimal price = orderMapper.selectProductPrice(productId);
            if (price == null) {
                return false;                              // 商品不存在
            }

            // 2. 扣减库存，库存不足时影响行数为0
            if (orderMapper.decreaseStock(productId, quantity) == 0) {
                return false;
            }

            // 3. 生成订单主记录
            Order order = new Order();
            order.setOrderNo(new SimpleDateFormat("yyyyMMddHHmmss").format(new Date())
                    + (int) (Math.random() * 1000));       // 订单号：时间+随机数
            order.setUserId(userId);
            order.setTotalAmount(price.multiply(BigDecimal.valueOf(quantity)));
            order.setStatus("unpaid");
            orderMapper.insert(order);                     // 插入后order.id被回填

            // 4. 生成订单明细
            OrderItem item = new OrderItem();
            item.setOrderId(order.getId());
            item.setProductId(productId);
            item.setQuantity(quantity);
            item.setPrice(price);
            itemMapper.insertBatch(Collections.singletonList(item));

            session.commit();                              // 全部成功才提交
            return true;
        } catch (Exception e) {
            if (session != null) {
                session.rollback();                        // 出错回滚，保证数据一致
            }
            throw new RuntimeException("下单失败", e);
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public List<Order> getOrdersByUser(Integer userId) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(OrderMapper.class).selectByUserId(userId);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<Order> getAllOrders() {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(OrderMapper.class).selectAll();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public Order getOrderById(Integer id) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(OrderMapper.class).selectById(id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<OrderItem> getOrderItems(Integer orderId) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(OrderItemMapper.class).selectByOrderId(orderId);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public boolean updateStatus(Integer orderId, String status) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(OrderMapper.class).updateStatus(orderId, status) > 0;
        } finally {
            if (session != null) session.close();
        }
    }
}
