CREATE DATABASE IF NOT EXISTS `product_ser`;

USE `product_ser`;

DROP TABLE IF EXISTS product;

-- 商品表 (Product)
CREATE TABLE IF NOT EXISTS product
(
    id            BIGINT PRIMARY KEY, -- 商品ID
    `name`        VARCHAR(255) COMMENT '商品名称',
    `description` VARCHAR(255) COMMENT '商品描述',
    price         DECIMAL(10, 2) COMMENT '商品价格',
    stock         INT COMMENT '商品库存'
);

DROP TABLE IF EXISTS product_review;

-- 商品评价表 (ProductReview)
CREATE TABLE IF NOT EXISTS product_review
(
    id          BIGINT PRIMARY KEY, -- 评价ID
    product_id  BIGINT COMMENT '关联商品ID',
    member_id   BIGINT COMMENT '关联会员ID',
    rating      INT COMMENT '评分',
    `comment`   TEXT COMMENT '评论内容',
    review_date DATETIME COMMENT '评价日期',
    FOREIGN KEY (product_id) REFERENCES product (id)
);