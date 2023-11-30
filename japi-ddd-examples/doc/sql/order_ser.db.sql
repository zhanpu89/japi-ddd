CREATE DATABASE IF NOT EXISTS `order_ser`;

USE `order_ser`;

DROP TABLE IF EXISTS `order`;

-- 订单表 (Order)
CREATE TABLE IF NOT EXISTS `order`
(
    id           BIGINT PRIMARY KEY, -- 订单ID
    member_id    BIGINT COMMENT '关联会员ID',
    order_date   DATETIME COMMENT '下单日期',
    total_amount DECIMAL(10, 2) COMMENT '订单总金额'
);

DROP TABLE IF EXISTS order_detail;

-- 订单详情表 (OrderDetail)
CREATE TABLE IF NOT EXISTS order_detail
(
    id         BIGINT PRIMARY KEY, -- 订单详情ID
    order_id   BIGINT COMMENT '关联订单ID',
    product_id BIGINT COMMENT '关联商品ID',
    quantity   INT COMMENT '商品数量',
    FOREIGN KEY (order_id) REFERENCES `order` (id)
);