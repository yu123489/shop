package com.shop.service;

import com.shop.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> selectPage(Integer categoryId, String keyword, int page, int pageSize);

    int count(Integer categoryId, String keyword);

    Product getById(Integer id);

    // 返回 null 表示成功，否则返回错误提示
    String add(Product product);

    String update(Product product);

    String delete(Integer id);

    String changeStatus(Integer id, Integer status);

    List<Product> selectAllOnSale();
}