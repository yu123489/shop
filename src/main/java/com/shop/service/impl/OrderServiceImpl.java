package com.shop.service.impl;

import com.shop.dao.CartMapper;
import com.shop.dao.OrderItemMapper;
import com.shop.dao.OrderMapper;
import com.shop.entity.Cart;
import com.shop.entity.Order;
import com.shop.entity.OrderItem;
import com.shop.service.OrderService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

    @Override
    public String createOrderFromCart(Integer userId) {
        if (userId == null) {
            return "未登录，无法下单";
        }
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);   // 手动提交，用事务
            CartMapper cartMapper = session.getMapper(CartMapper.class);
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            OrderItemMapper itemMapper = session.getMapper(OrderItemMapper.class);

            // 1. 查购物车全部条目
            List<Cart> carts = cartMapper.selectByUser(userId);
            if (carts == null || carts.isEmpty()) {
                return "购物车为空，先去挑点东西";
            }

            // 2. 逐条校验上架状态与库存，并累计总金额
            BigDecimal total = BigDecimal.ZERO;
            for (Cart c : carts) {
                if (c.getProductStatus() == null || c.getProductStatus() != 1) {
                    session.rollback();
                    return "商品已下架：" + c.getProductName();
                }
                if (c.getStock() == null || c.getStock() < c.getQuantity()) {
                    session.rollback();
                    return "库存不足：" + c.getProductName();
                }
                total = total.add(c.getPrice().multiply(BigDecimal.valueOf(c.getQuantity())));
            }

            // 3. 扣减库存，任一条失败整体回滚
            for (Cart c : carts) {
                if (orderMapper.decreaseStock(c.getProductId(), c.getQuantity()) == 0) {
                    session.rollback();
                    return "库存不足：" + c.getProductName();
                }
            }

            // 4. 插入订单主表
            Order order = new Order();
            order.setOrderNo(new SimpleDateFormat("yyyyMMddHHmmss").format(new Date())
                    + (int) (Math.random() * 1000));
            order.setUserId(userId);
            order.setTotalAmount(total);
            order.setStatus("unpaid");
            orderMapper.insert(order);   // 插入后 order.id 被回填

            // 5. 批量插入订单明细
            List<OrderItem> items = new ArrayList<>();
            for (Cart c : carts) {
                OrderItem item = new OrderItem();
                item.setOrderId(order.getId());
                item.setProductId(c.getProductId());
                item.setQuantity(c.getQuantity());
                item.setPrice(c.getPrice());
                items.add(item);
            }
            itemMapper.insertBatch(items);

            // 6. 清空购物车
            cartMapper.deleteByUser(userId);

            session.commit();            // 全部成功才提交
            return null;                 // null 表示成功
        } catch (Exception e) {
            if (session != null) {
                session.rollback();
            }
            e.printStackTrace();
            return "下单失败，请稍后重试";
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

}
