-- 创建数据库
CREATE DATABASE IF NOT EXISTS `refueling_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `refueling_db`;

-- 用户表
CREATE TABLE IF NOT EXISTS `users` (
                                       `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
                                       `username` varchar(50) NOT NULL COMMENT '用户名',
    `password` varchar(100) NOT NULL COMMENT '密码',
    `real_name` varchar(50) DEFAULT NULL COMMENT '真实姓名',
    `role` varchar(20) DEFAULT 'admin' COMMENT '角色：admin-管理员，driver-司机，warehouse-仓库',
    `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
    `email` varchar(50) DEFAULT NULL COMMENT '邮箱',
    `avatar` varchar(200) DEFAULT NULL COMMENT '头像',
    `status` tinyint DEFAULT 1 COMMENT '状态：1-启用，0-禁用',
    `remarks` varchar(500) DEFAULT NULL COMMENT '备注',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 司机表
CREATE TABLE IF NOT EXISTS `drivers` (
                                         `id` bigint NOT NULL AUTO_INCREMENT COMMENT '司机ID',
                                         `driver_name` varchar(50) NOT NULL COMMENT '司机姓名',
    `phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
    `license_number` varchar(50) DEFAULT NULL COMMENT '驾驶证号',
    `status` tinyint DEFAULT 1 COMMENT '状态：1-在职，0-离职',
    `remarks` varchar(500) DEFAULT NULL COMMENT '备注',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    INDEX `idx_driver_name` (`driver_name`),
    INDEX `idx_phone` (`phone`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='司机表';

-- 车辆表
CREATE TABLE IF NOT EXISTS `vehicles` (
                                          `id` bigint NOT NULL AUTO_INCREMENT COMMENT '车辆ID',
                                          `license_plate` varchar(20) NOT NULL COMMENT '车牌号',
    `vehicle_model` varchar(50) DEFAULT NULL COMMENT '车型',
    `vehicle_type` varchar(20) DEFAULT NULL COMMENT '车辆类型',
    `status` tinyint DEFAULT 1 COMMENT '状态：1-正常，0-停用',
    `remarks` varchar(500) DEFAULT NULL COMMENT '备注',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_license_plate` (`license_plate`),
    INDEX `idx_status` (`status`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='车辆表';

-- 加油记录表
CREATE TABLE IF NOT EXISTS `refueling_records` (
                                                   `id` bigint NOT NULL AUTO_INCREMENT COMMENT '记录ID',
                                                   `refuel_date` date NOT NULL COMMENT '加油日期',
                                                   `vehicle_id` bigint NOT NULL COMMENT '车辆ID',
                                                   `driver_id` bigint NOT NULL COMMENT '司机ID',
                                                   `public_rental_fee` decimal(10,2) DEFAULT NULL COMMENT '公租费',
    `refueling_fee` decimal(10,2) NOT NULL COMMENT '加油费',
    `refueling_amount` decimal(10,2) NOT NULL COMMENT '加油量',
    `refueling_unit` varchar(10) DEFAULT 'L' COMMENT '计量单位：L-升，kg-公斤',
    `remarks` text COMMENT '备注',
    `driver_signature` text COMMENT '司机签字（Base64图片）',
    `warehouse_signature` text COMMENT '仓库签字（Base64图片）',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    INDEX `idx_refuel_date` (`refuel_date`),
    INDEX `idx_vehicle_id` (`vehicle_id`),
    INDEX `idx_driver_id` (`driver_id`),
    INDEX `idx_create_time` (`create_time`),
    CONSTRAINT `fk_refueling_vehicle` FOREIGN KEY (`vehicle_id`) REFERENCES `vehicles` (`id`) ON DELETE RESTRICT,
    CONSTRAINT `fk_refueling_driver` FOREIGN KEY (`driver_id`) REFERENCES `drivers` (`id`) ON DELETE RESTRICT
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='加油记录表';

-- 插入默认数据
INSERT IGNORE INTO `users` (`username`, `password`, `real_name`, `role`, `phone`, `email`, `status`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKZPZ5M4TNc2K4ZINU5qN1LZ9nXe', '系统管理员', 'admin', '13800138000', 'admin@refueling.com', 1),
('driver1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKZPZ5M4TNc2K4ZINU5qN1LZ9nXe', '司机张三', 'driver', '13800138001', 'driver1@refueling.com', 1),
('warehouse1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKZPZ5M4TNc2K4ZINU5qN1LZ9nXe', '仓库李四', 'warehouse', '13800138002', 'warehouse1@refueling.com', 1);

INSERT IGNORE INTO `drivers` (`driver_name`, `phone`, `license_number`, `status`) VALUES
('张三', '13800138001', 'A123456789', 1),
('李四', '13800138002', 'B123456789', 1),
('王五', '13800138003', 'C123456789', 1),
('赵六', '13800138004', 'D123456789', 1),
('孙七', '13800138005', 'E123456789', 1);

INSERT IGNORE INTO `vehicles` (`license_plate`, `vehicle_model`, `vehicle_type`, `status`) VALUES
('浙A12345', '货车', '货运车辆', 1),
('浙B67890', '客车', '客运车辆', 1),
('浙C11223', '轿车', '公务用车', 1),
('浙D33445', '面包车', '货运车辆', 1),
('浙E55667', 'SUV', '公务用车', 1);

-- 插入测试加油记录
INSERT IGNORE INTO `refueling_records` (`refuel_date`, `vehicle_id`, `driver_id`, `public_rental_fee`, `refueling_fee`, `refueling_amount`, `refueling_unit`, `remarks`) VALUES
('2024-01-15', 1, 1, 500.00, 800.00, 100.00, 'L', '高速公路加油'),
('2024-01-16', 2, 2, 600.00, 900.00, 120.00, 'L', '市区加油站'),
('2024-01-17', 3, 3, 400.00, 700.00, 80.00, 'L', '公务出行加油'),
('2024-01-18', 4, 4, 550.00, 850.00, 110.00, 'L', '货运加油'),
('2024-01-19', 5, 5, 450.00, 750.00, 90.00, 'L', '日常维护加油');