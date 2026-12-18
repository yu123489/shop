package com.shop.service.impl;

import com.shop.dao.CartMapper;
import com.shop.dao.ProductMapper;
import com.shop.entity.Cart;
import com.shop.entity.Product;
import com.shop.service.CartService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.math.BigDecimal;
import java.util.List;

public class CartServiceImpl implements CartService {

    @Override
    public List<Cart> getCartPage(Integer userId, int page, int pageSize) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            CartMapper mapper = session.getMapper(CartMapper.class);
            int offset = (page - 1) * pageSize;
            return mapper.selectPageByUser(userId, offset, pageSize);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public int countCart(Integer userId) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(CartMapper.class).countByUser(userId);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public BigDecimal getTotalAmount(Integer userId) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            BigDecimal total = session.getMapper(CartMapper.class).sumTotalByUser(userId);
            return total == null ? BigDecimal.ZERO : total;
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String addToCart(Integer userId, Integer productId, Integer quantity) {
        if (userId == null) return "请先登录";
        if (productId == null) return "商品ID不能为空";
        if (quantity == null || quantity < 1) return "加入数量不能小于1";

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);
            CartMapper cartMapper = session.getMapper(CartMapper.class);
            ProductMapper productMapper = session.getMapper(ProductMapper.class);

            Product product = productMapper.selectById(productId);
            if (product == null) {
                return "商品不存在";
            }
            if (product.getStatus() == null || product.getStatus() != 1) {
                return "商品已下架，不能加入购物车";
            }

            Cart exist = cartMapper.selectByUserAndProduct(userId, productId);
            if (exist != null) {
                int newQuantity = exist.getQuantity() + quantity;
                if (newQuantity > product.getStock()) {
                    return "加入数量超过商品库存，当前库存为 " + product.getStock();
                }
                cartMapper.updateQuantity(exist.getId(), userId, newQuantity);
            } else {
                if (quantity > product.getStock()) {
                    return "加入数量超过商品库存，当前库存为 " + product.getStock();
                }
                Cart cart = new Cart();
                cart.setUserId(userId);
                cart.setProductId(productId);
                cart.setQuantity(quantity);
                cartMapper.insert(cart);
            }

            session.commit();
            return null;
        } catch (Exception e) {
            if (session != null) session.rollback();
            return "加入购物车失败：" + e.getMessage();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String updateQuantity(Integer userId, Integer cartId, Integer quantity) {
        if (userId == null) return "请先登录";
        if (cartId == null) return "购物车条目ID不能为空";
        if (quantity == null || quantity < 1) return "数量不能小于1";

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);
            CartMapper cartMapper = session.getMapper(CartMapper.class);
            ProductMapper productMapper = session.getMapper(ProductMapper.class);

            Cart cart = cartMapper.selectByIdAndUser(cartId, userId);
            if (cart == null) {
                return "购物车条目不存在";
            }

            Product product = productMapper.selectById(cart.getProductId());
            if (product == null) {
                return "商品不存在";
            }
            if (quantity > product.getStock()) {
                return "数量超过商品库存，当前库存为 " + product.getStock();
            }

            cartMapper.updateQuantity(cartId, userId, quantity);
            session.commit();
            return null;
        } catch (Exception e) {
            if (session != null) session.rollback();
            return "修改数量失败：" + e.getMessage();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String deleteItem(Integer userId, Integer cartId) {
        if (userId == null) return "请先登录";
        if (cartId == null) return "购物车条目ID不能为空";

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);
            CartMapper cartMapper = session.getMapper(CartMapper.class);

            Cart cart = cartMapper.selectByIdAndUser(cartId, userId);
            if (cart == null) {
                return "购物车条目不存在";
            }

            cartMapper.deleteByIdAndUser(cartId, userId);
            session.commit();
            return null;
        } catch (Exception e) {
            if (session != null) session.rollback();
            return "删除购物车条目失败：" + e.getMessage();
        } finally {
            if (session != null) session.close();
        }
    }
}