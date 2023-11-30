CREATE DATABASE IF NOT EXISTS `member_ser`;

USE `member_ser`;

DROP TABLE IF EXISTS member;

-- 会员表 (Member)
CREATE TABLE IF NOT EXISTS member
(
    id                BIGINT PRIMARY KEY AUTO_INCREMENT, -- 会员ID
    username          VARCHAR(255) COMMENT '用户名',
    `password`        VARCHAR(255) COMMENT '密码',
    email             VARCHAR(255) COMMENT '邮箱',
    phone             VARCHAR(20) COMMENT '手机号',
    registration_date DATETIME COMMENT '注册日期',
    total_points      INT COMMENT '总积分'
);

DROP TABLE IF EXISTS member_level;

-- 会员等级表 (MemberLevel)
CREATE TABLE IF NOT EXISTS member_level
(
    id                BIGINT PRIMARY KEY AUTO_INCREMENT, -- 等级ID
    level_name        VARCHAR(255) COMMENT '等级名称',
    level_description VARCHAR(255) COMMENT '等级描述',
    min_points        INT COMMENT '最低积分要求'
);