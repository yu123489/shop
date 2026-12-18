package com.shop.dao;

import com.shop.entity.Cart;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface CartMapper {

    // 分页查询某用户的购物车，联表带出商品名称、单价、库存、图片、小计
    List<Cart> selectPageByUser(@Param("userId") Integer userId,
                                @Param("offset") int offset,
                                @Param("pageSize") int pageSize);

    // 某用户购物车总条数
    int countByUser(@Param("userId") Integer userId);

    // 某用户购物车合计金额
    BigDecimal sumTotalByUser(@Param("userId") Integer userId);

    // 按用户+商品查是否已在购物车
    Cart selectByUserAndProduct(@Param("userId") Integer userId,
                                @Param("productId") Integer productId);

    // 按购物车id+用户id查，防止改到别人的购物车
    Cart selectByIdAndUser(@Param("id") Integer id,
                           @Param("userId") Integer userId);

    // 加入购物车
    int insert(Cart cart);

    // 修改数量
    int updateQuantity(@Param("id") Integer id,
                       @Param("userId") Integer userId,
                       @Param("quantity") Integer quantity);

    // 删除条目
    int deleteByIdAndUser(@Param("id") Integer id,
                          @Param("userId") Integer userId);

    // 不分页查询某用户全部购物车条目（结算用）
    List<Cart> selectByUser(@Param("userId") Integer userId);

    // 清空某用户购物车（下单成功后调用）
    int deleteByUser(@Param("userId") Integer userId);

}