package com.shop.service;

import com.shop.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> listAll();

    Category getById(Integer id);

    /** 新增或修改：成功返回 null，失败返回错误提示 */
    String save(Category category);

    /** 删除：成功返回 null，失败返回错误提示 */
    String delete(Integer id);
}
