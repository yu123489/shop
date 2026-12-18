package com.shop.dao;

import com.shop.entity.Product;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ProductMapper {

    List<Product> selectPage(@Param("categoryId") Integer categoryId,
                             @Param("keyword") String keyword,
                             @Param("offset") int offset,
                             @Param("pageSize") int pageSize);

    int count(@Param("categoryId") Integer categoryId,
              @Param("keyword") String keyword);

    Product selectById(@Param("id") Integer id);

    int insert(Product product);

    int update(Product product);

    int deleteById(@Param("id") Integer id);

    int updateStatus(@Param("id") Integer id,
                     @Param("status") Integer status);

    // 删除前检查是否已有订单明细
    int countOrderItemByProductId(@Param("id") Integer id);

    // 校验分类是否存在
    int countCategoryById(@Param("categoryId") Integer categoryId);

    // 供购物车/订单查询上架商品
    List<Product> selectAllOnSale();
}