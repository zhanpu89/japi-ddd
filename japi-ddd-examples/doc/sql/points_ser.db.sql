CREATE DATABASE IF NOT EXISTS `points_ser`;

USE `points_ser`;

DROP TABLE IF EXISTS points_record;

-- 积分记录表 (PointsRecord)
CREATE TABLE IF NOT EXISTS points_record
(
    id          BIGINT PRIMARY KEY AUTO_INCREMENT, -- 记录ID
    member_id   BIGINT COMMENT '关联会员ID',
    points      INT COMMENT '积分数值',
    record_type VARCHAR(50) COMMENT '记录类型 (获取/兑换)',
    record_date DATETIME COMMENT '记录日期'
);