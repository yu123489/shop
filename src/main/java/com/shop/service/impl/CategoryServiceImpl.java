package com.shop.service.impl;

import com.shop.dao.CategoryMapper;
import com.shop.entity.Category;
import com.shop.service.CategoryService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {

    @Override
    public List<Category> listAll() {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(CategoryMapper.class).selectAll();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public Category getById(Integer id) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(CategoryMapper.class).selectById(id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String save(Category category) {
        if (category == null || category.getName() == null || category.getName().trim().isEmpty()) {
            return "分类名称不能为空";
        }
        if (category.getName().trim().length() > 50) {
            return "分类名称不能超过 50 个字符";
        }
        if (category.getSortOrder() == null) {
            category.setSortOrder(0);
        }

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            CategoryMapper mapper = session.getMapper(CategoryMapper.class);
            // id 为空是新增，有值是修改
            int rows = category.getId() == null
                    ? mapper.insert(category)
                    : mapper.update(category);
            return rows > 0 ? null : "保存失败，请稍后重试";
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String delete(Integer id) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            CategoryMapper mapper = session.getMapper(CategoryMapper.class);

            // 有商品的分类不能删，否则外键报错
            int count = mapper.countProducts(id);
            if (count > 0) {
                return "该分类下还有 " + count + " 个商品，不能删除";
            }
            return mapper.delete(id) > 0 ? null : "删除失败，分类可能已不存在";
        } finally {
            if (session != null) session.close();
        }
    }
}
