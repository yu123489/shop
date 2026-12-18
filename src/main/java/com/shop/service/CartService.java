package com.shop.service;

import com.shop.entity.Cart;

import java.math.BigDecimal;
import java.util.List;

public interface CartService {

    List<Cart> getCartPage(Integer userId, int page, int pageSize);

    int countCart(Integer userId);

    BigDecimal getTotalAmount(Integer userId);

    // 返回 null 表示成功，否则返回错误提示
    String addToCart(Integer userId, Integer productId, Integer quantity);

    String updateQuantity(Integer userId, Integer cartId, Integer quantity);

    String deleteItem(Integer userId, Integer cartId);
}