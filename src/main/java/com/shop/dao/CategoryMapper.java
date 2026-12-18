package com.shop.dao;

import com.shop.entity.Category;

import java.util.List;

public interface CategoryMapper {
    List<Category> selectAll();          // 查询全部，按排序号升序
    Category selectById(Integer id);      // 根据 id 查询
    int insert(Category category);        // 新增
    int update(Category category);        // 修改
    int delete(Integer id);               // 删除
    int countProducts(Integer categoryId);// 该分类下的商品数量（删除前校验）
}
