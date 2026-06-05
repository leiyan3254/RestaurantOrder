-- 餐厅点餐系统 数据库建表脚本
-- 请在 MySQL Workbench 8.0 CE 中执行此脚本

-- 创建数据库
CREATE DATABASE IF NOT EXISTS restaurant DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_general_ci;

USE restaurant;

-- 用户表
CREATE TABLE IF NOT EXISTS user (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户编号',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(50) NOT NULL COMMENT '密码',
    role VARCHAR(10) NOT NULL DEFAULT 'customer' COMMENT '角色：admin管理员/customer顾客'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 菜品表
CREATE TABLE IF NOT EXISTS dish (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '菜品编号',
    name VARCHAR(100) NOT NULL COMMENT '菜品名称',
    price DOUBLE NOT NULL COMMENT '价格',
    category VARCHAR(50) NOT NULL COMMENT '分类：主食/凉菜/热菜/饮品',
    available INT NOT NULL DEFAULT 1 COMMENT '是否可用：1可用 0下架'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

-- 订单表
CREATE TABLE IF NOT EXISTS order_record (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '订单编号',
    user_id INT NOT NULL COMMENT '下单用户编号',
    dish_id INT NOT NULL COMMENT '菜品编号',
    quantity INT NOT NULL COMMENT '数量',
    order_time DATETIME NOT NULL COMMENT '下单时间',
    status VARCHAR(10) NOT NULL DEFAULT '已下单' COMMENT '状态：已下单/已完成/已取消',
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (dish_id) REFERENCES dish(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 插入默认管理员账号
INSERT INTO user(username, password, role) VALUES('admin', 'admin123', 'admin');

-- 插入示例菜品数据
INSERT INTO dish(name, price, category) VALUES
('宫保鸡丁', 38.00, '热菜'),
('鱼香肉丝', 35.00, '热菜'),
('凉拌黄瓜', 12.00, '凉菜'),
('皮蛋豆腐', 15.00, '凉菜'),
('蛋炒饭', 18.00, '主食'),
('扬州炒饭', 22.00, '主食'),
('可乐', 5.00, '饮品'),
('鲜榨橙汁', 12.00, '饮品'),
('红烧肉', 45.00, '热菜'),
('清炒时蔬', 18.00, '热菜');
