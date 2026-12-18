package com.shop.service.impl;

import com.shop.dao.ProductMapper;
import com.shop.entity.Product;
import com.shop.service.ProductService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.math.BigDecimal;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    @Override
    public List<Product> selectPage(Integer categoryId, String keyword, int page, int pageSize) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            ProductMapper mapper = session.getMapper(ProductMapper.class);
            int offset = (page - 1) * pageSize;
            return mapper.selectPage(categoryId, keyword, offset, pageSize);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public int count(Integer categoryId, String keyword) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(ProductMapper.class).count(categoryId, keyword);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public Product getById(Integer id) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(ProductMapper.class).selectById(id);
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String add(Product product) {
        String err = validate(product);
        if (err != null) return err;

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);
            ProductMapper mapper = session.getMapper(ProductMapper.class);

            if (mapper.countCategoryById(product.getCategoryId()) == 0) {
                return "商品分类不存在";
            }
            if (product.getStatus() == null) {
                product.setStatus(1);
            }

            mapper.insert(product);
            session.commit();
            return null;
        } catch (Exception e) {
            if (session != null) session.rollback();
            return "新增商品失败：" + e.getMessage();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String update(Product product) {
        if (product.getId() == null) return "商品ID不能为空";
        String err = validate(product);
        if (err != null) return err;

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);
            ProductMapper mapper = session.getMapper(ProductMapper.class);

            if (mapper.selectById(product.getId()) == null) {
                return "商品不存在";
            }
            if (mapper.countCategoryById(product.getCategoryId()) == 0) {
                return "商品分类不存在";
            }

            mapper.update(product);
            session.commit();
            return null;
        } catch (Exception e) {
            if (session != null) session.rollback();
            return "修改商品失败：" + e.getMessage();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String delete(Integer id) {
        if (id == null) return "商品ID不能为空";

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);
            ProductMapper mapper = session.getMapper(ProductMapper.class);

            if (mapper.selectById(id) == null) {
                return "商品不存在";
            }
            if (mapper.countOrderItemByProductId(id) > 0) {
                return "该商品已产生订单明细，不能删除";
            }

            mapper.deleteById(id);
            session.commit();
            return null;
        } catch (Exception e) {
            if (session != null) session.rollback();
            return "删除商品失败：" + e.getMessage();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public String changeStatus(Integer id, Integer status) {
        if (id == null) return "商品ID不能为空";
        if (status == null || (status != 0 && status != 1)) {
            return "商品状态只能为0或1";
        }

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession(false);
            ProductMapper mapper = session.getMapper(ProductMapper.class);

            if (mapper.selectById(id) == null) {
                return "商品不存在";
            }

            mapper.updateStatus(id, status);
            session.commit();
            return null;
        } catch (Exception e) {
            if (session != null) session.rollback();
            return "修改商品状态失败：" + e.getMessage();
        } finally {
            if (session != null) session.close();
        }
    }

    @Override
    public List<Product> selectAllOnSale() {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            return session.getMapper(ProductMapper.class).selectAllOnSale();
        } finally {
            if (session != null) session.close();
        }
    }

    private String validate(Product p) {
        if (p == null) return "商品信息不能为空";
        if (p.getName() == null || p.getName().trim().isEmpty()) {
            return "商品名称不能为空";
        }
        if (p.getCategoryId() == null) {
            return "请选择商品分类";
        }
        if (p.getPrice() == null || p.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            return "商品价格不能小于0";
        }
        if (p.getStock() == null || p.getStock() < 0) {
            return "商品库存不能小于0";
        }
        return null;
    }
}