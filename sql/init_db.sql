-- ============================================================
-- 购物系统数据库初始化脚本（MySQL 8.0）
-- 用法：在 MySQL 中直接执行本文件，或在命令行：
--       mysql -u root -p < sql/init_db.sql
-- 注意：脚本会删除已存在的同名表，请勿在正式库中执行
-- ============================================================

DROP DATABASE IF EXISTS shop;
CREATE DATABASE shop DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE shop;

-- ------------------------------------------------------------
-- 1. 用户表（登录注册 + 角色权限）
-- ------------------------------------------------------------
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    username    VARCHAR(50)  NOT NULL UNIQUE     COMMENT '登录账号（唯一）',
    password    VARCHAR(100) NOT NULL            COMMENT '登录密码（加分项可做加密存储）',
    nickname    VARCHAR(50)                      COMMENT '昵称',
    phone       VARCHAR(20)                      COMMENT '手机号',
    email       VARCHAR(100)                     COMMENT '邮箱',
    role        VARCHAR(20)  NOT NULL DEFAULT 'user' COMMENT '角色：user 普通用户 / admin 管理员',
    status      TINYINT      NOT NULL DEFAULT 1  COMMENT '状态：1 正常 / 0 禁用',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ------------------------------------------------------------
-- 2. 商品分类表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS t_category;
CREATE TABLE t_category (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    name        VARCHAR(50) NOT NULL            COMMENT '分类名称',
    sort_order  INT         NOT NULL DEFAULT 0  COMMENT '排序号，越小越靠前',
    create_time DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分类表';

-- ------------------------------------------------------------
-- 3. 商品表（核心业务表）
-- ------------------------------------------------------------
DROP TABLE IF EXISTS t_product;
CREATE TABLE t_product (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    category_id INT            NOT NULL         COMMENT '所属分类 id',
    name        VARCHAR(100)   NOT NULL         COMMENT '商品名称',
    price       DECIMAL(10, 2) NOT NULL         COMMENT '单价（元）',
    stock       INT            NOT NULL DEFAULT 0 COMMENT '库存数量',
    image_url   VARCHAR(255)                    COMMENT '商品图片地址',
    description VARCHAR(500)                    COMMENT '商品描述',
    status      TINYINT        NOT NULL DEFAULT 1 COMMENT '状态：1 上架 / 0 下架',
    create_time DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '上架时间',
    CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES t_category (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- ------------------------------------------------------------
-- 4. 订单表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS t_order;
CREATE TABLE t_order (
    id           INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    order_no     VARCHAR(50)    NOT NULL UNIQUE COMMENT '订单编号（唯一）',
    user_id      INT            NOT NULL         COMMENT '下单用户 id',
    total_amount DECIMAL(10, 2) NOT NULL DEFAULT 0 COMMENT '订单总金额',
    status       VARCHAR(20)    NOT NULL DEFAULT 'unpaid' COMMENT '状态：unpaid 未支付 / paid 已支付 / shipped 已发货 / done 已完成 / cancel 已取消',
    create_time  DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
    CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES t_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ------------------------------------------------------------
-- 5. 订单明细表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS t_order_item;
CREATE TABLE t_order_item (
    id         INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    order_id   INT            NOT NULL         COMMENT '所属订单 id',
    product_id INT            NOT NULL         COMMENT '商品 id',
    quantity   INT            NOT NULL DEFAULT 1 COMMENT '购买数量',
    price      DECIMAL(10, 2) NOT NULL         COMMENT '下单时单价',
    CONSTRAINT fk_item_order   FOREIGN KEY (order_id)   REFERENCES t_order (id),
    CONSTRAINT fk_item_product FOREIGN KEY (product_id) REFERENCES t_product (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

-- ------------------------------------------------------------
-- 6. 购物车表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS t_cart;
CREATE TABLE t_cart (
                        id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
                        user_id     INT NOT NULL COMMENT '用户 id',
                        product_id  INT NOT NULL COMMENT '商品 id',
                        quantity    INT NOT NULL DEFAULT 1 COMMENT '数量',
                        create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
                        UNIQUE KEY uk_user_product (user_id, product_id),
                        CONSTRAINT fk_cart_user    FOREIGN KEY (user_id)    REFERENCES t_user (id),
                        CONSTRAINT fk_cart_product FOREIGN KEY (product_id) REFERENCES t_product (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';


-- ============================================================
-- 初始化测试数据
-- ============================================================

-- 测试账号（密码均为明文 123456，后期做加密加分项时再统一修改）
INSERT INTO t_user (username, password, nickname, phone, email, role) VALUES
('admin', '123456', '系统管理员', '13800000001', 'admin@shop.com', 'admin'),
('zhangsan', '123456', '张三', '13800000002', 'zhangsan@shop.com', 'user'),
('lisi', '123456', '李四', '13800000003', 'lisi@shop.com', 'user');

-- 商品分类
INSERT INTO t_category (name, sort_order) VALUES
('手机数码', 1),
('电脑办公', 2),
('家用电器', 3),
('图书文具', 4);

-- 商品
INSERT INTO t_product (category_id, name, price, stock, image_url, description) VALUES
(1, '智能手机 Pro', 4999.00, 50, 'images/phone1.jpg', '6.7 英寸全面屏，256G 存储'),
(1, '无线蓝牙耳机', 299.00, 120, 'images/earphone.jpg', '主动降噪，续航 30 小时'),
(2, '轻薄笔记本电脑', 5999.00, 30, 'images/laptop.jpg', '14 英寸，16G 内存，512G 固态'),
(2, '机械键盘', 399.00, 80, 'images/keyboard.jpg', '87 键，红轴'),
(3, '电饭煲', 359.00, 40, 'images/cooker.jpg', '4L 容量，智能预约'),
(3, '空气净化器', 1299.00, 15, 'images/purifier.jpg', '除醛除霾，静音'),
(4, 'Java 编程入门', 59.00, 200, 'images/book_java.jpg', '零基础学 Java'),
(4, '中性笔套装', 19.90, 500, 'images/pen.jpg', '12 支装，黑色');

-- 订单（示例）
INSERT INTO t_order (order_no, user_id, total_amount, status) VALUES
('202512170001', 2, 5298.00, 'paid'),
('202512170002', 3, 399.00, 'unpaid');

-- 订单明细
INSERT INTO t_order_item (order_id, product_id, quantity, price) VALUES
(1, 1, 1, 4999.00),
(1, 2, 1, 299.00),
(2, 4, 1, 399.00);
