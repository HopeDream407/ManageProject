-- 机构积分管理系统数据库设计
-- 创建数据库
CREATE DATABASE IF NOT EXISTS point_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE point_management;

-- 1. 机构表（organization）
CREATE TABLE IF NOT EXISTS `organization` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(100) NOT NULL COMMENT '机构名称',
    `type` VARCHAR(20) NOT NULL COMMENT '机构类型：GROUP-集团,MANAGEMENT_CENTER-管理中心,DIRECT_DEPT-直属部门,OFFICE-办公室,COMPANY-公司,DEPARTMENT-部门',
    `parent_id` BIGINT DEFAULT NULL COMMENT '父机构ID',
    `level` INT NOT NULL COMMENT '层级：1-集团,2-公司/管理中心等,3-部门',
    `sort_order` INT DEFAULT 0 COMMENT '排序号',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-启用,0-停用',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_parent_id` (`parent_id`),
    KEY `idx_type` (`type`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='机构表';

-- 2. 员工表（employee）
CREATE TABLE IF NOT EXISTS `employee` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(50) NOT NULL COMMENT '员工姓名',
    `employee_no` VARCHAR(50) NOT NULL COMMENT '员工工号',
    `org_id` BIGINT NOT NULL COMMENT '所属机构ID',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `wechat_openid` VARCHAR(100) DEFAULT NULL COMMENT '微信openid',
    `password` VARCHAR(100) DEFAULT NULL COMMENT '登录密码（加密）',
    `role` VARCHAR(20) DEFAULT 'EMPLOYEE' COMMENT '角色：GROUP_ADMIN-集团管理员,COMPANY_ADMIN-公司管理员,DEPT_ADMIN-部门管理员,EMPLOYEE-普通员工',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-在职,0-离职',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_employee_no` (`employee_no`),
    KEY `idx_org_id` (`org_id`),
    KEY `idx_wechat_openid` (`wechat_openid`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工表';

-- 3. 积分规则表（point_rule）
CREATE TABLE IF NOT EXISTS `point_rule` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `rule_name` VARCHAR(100) NOT NULL COMMENT '规则名称',
    `category` VARCHAR(50) NOT NULL COMMENT '规则分类',
    `point_value` INT NOT NULL COMMENT '分值（正数为加分，负数为扣分）',
    `rule_type` VARCHAR(20) NOT NULL COMMENT '规则类型：ADD-加分,DEDUCT-扣分',
    `description` TEXT DEFAULT NULL COMMENT '规则说明',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-启用,0-停用',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_category` (`category`),
    KEY `idx_status` (`status`),
    KEY `idx_rule_type` (`rule_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分规则表';

-- 4. 积分记录表（point_record）
CREATE TABLE IF NOT EXISTS `point_record` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `employee_id` BIGINT NOT NULL COMMENT '员工ID',
    `employee_name` VARCHAR(50) NOT NULL COMMENT '员工姓名（冗余）',
    `org_id` BIGINT NOT NULL COMMENT '员工所属机构ID',
    `org_name` VARCHAR(100) NOT NULL COMMENT '机构名称（冗余）',
    `rule_id` BIGINT NOT NULL COMMENT '规则ID',
    `rule_name` VARCHAR(100) NOT NULL COMMENT '规则名称（冗余）',
    `point_value` INT NOT NULL COMMENT '本次积分值',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注说明',
    `creator_id` BIGINT NOT NULL COMMENT '录入人ID',
    `creator_name` VARCHAR(50) NOT NULL COMMENT '录入人姓名（冗余）',
    `year` INT NOT NULL COMMENT '年度',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-有效,0-作废',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_employee_id` (`employee_id`),
    KEY `idx_org_id` (`org_id`),
    KEY `idx_rule_id` (`rule_id`),
    KEY `idx_year` (`year`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分记录表';

-- 5. 机构积分统计表（organization_point）
CREATE TABLE IF NOT EXISTS `organization_point` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `org_id` BIGINT NOT NULL COMMENT '机构ID',
    `org_name` VARCHAR(100) NOT NULL COMMENT '机构名称（冗余）',
    `year` INT NOT NULL COMMENT '年度',
    `total_point` INT DEFAULT 0 COMMENT '总积分',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_org_year` (`org_id`, `year`),
    KEY `idx_year` (`year`),
    KEY `idx_total_point` (`total_point`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='机构积分统计表';

-- 6. 员工积分统计表（employee_point）
CREATE TABLE IF NOT EXISTS `employee_point` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `employee_id` BIGINT NOT NULL COMMENT '员工ID',
    `employee_name` VARCHAR(50) NOT NULL COMMENT '员工姓名（冗余）',
    `org_id` BIGINT NOT NULL COMMENT '所属机构ID',
    `org_name` VARCHAR(100) NOT NULL COMMENT '机构名称（冗余）',
    `year` INT NOT NULL COMMENT '年度',
    `total_point` INT DEFAULT 0 COMMENT '总积分',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_employee_year` (`employee_id`, `year`),
    KEY `idx_year` (`year`),
    KEY `idx_org_id` (`org_id`),
    KEY `idx_total_point` (`total_point`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工积分统计表';

-- 7. 积分历史归档表（point_history）
CREATE TABLE IF NOT EXISTS `point_history` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `year` INT NOT NULL COMMENT '年度',
    `data_type` VARCHAR(20) NOT NULL COMMENT '数据类型：ORG-机构,EMP-员工',
    `target_id` BIGINT NOT NULL COMMENT '目标ID（机构ID或员工ID）',
    `target_name` VARCHAR(100) NOT NULL COMMENT '目标名称',
    `total_point` INT NOT NULL COMMENT '年度总分',
    `ranking` INT DEFAULT NULL COMMENT '排名',
    `archive_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '归档时间',
    PRIMARY KEY (`id`),
    KEY `idx_year` (`year`),
    KEY `idx_data_type` (`data_type`),
    KEY `idx_target_id` (`target_id`),
    KEY `idx_ranking` (`ranking`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分历史归档表';

-- 初始化数据

-- 插入集团机构
INSERT INTO `organization` (`id`, `name`, `type`, `parent_id`, `level`, `sort_order`, `status`) 
VALUES (1, '集团总部', 'GROUP', NULL, 1, 1, 1);

-- 插入管理中心、直属部门、办公室
INSERT INTO `organization` (`name`, `type`, `parent_id`, `level`, `sort_order`, `status`) VALUES
('集团管理中心', 'MANAGEMENT_CENTER', 1, 2, 2, 1),
('集团人力资源部', 'DIRECT_DEPT', 1, 2, 3, 1),
('集团财务部', 'DIRECT_DEPT', 1, 2, 4, 1),
('集团办公室', 'OFFICE', 1, 2, 5, 1);

-- 插入公司
INSERT INTO `organization` (`name`, `type`, `parent_id`, `level`, `sort_order`, `status`) VALUES
('华东分公司', 'COMPANY', 1, 2, 6, 1),
('华南分公司', 'COMPANY', 1, 2, 7, 1);

-- 插入部门（华东分公司下属）
INSERT INTO `organization` (`name`, `type`, `parent_id`, `level`, `sort_order`, `status`) VALUES
('华东分公司-市场部', 'DEPARTMENT', 6, 3, 1, 1),
('华东分公司-技术部', 'DEPARTMENT', 6, 3, 2, 1);

-- 插入部门（华南分公司下属）
INSERT INTO `organization` (`name`, `type`, `parent_id`, `level`, `sort_order`, `status`) VALUES
('华南分公司-市场部', 'DEPARTMENT', 7, 3, 1, 1),
('华南分公司-技术部', 'DEPARTMENT', 7, 3, 2, 1);

-- 插入管理员账号（密码：123456，实际应该加密）
INSERT INTO `employee` (`name`, `employee_no`, `org_id`, `phone`, `password`, `role`, `status`) VALUES
('系统管理员', 'ADMIN001', 1, '13800000000', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'GROUP_ADMIN', 1),
('华东管理员', 'ADMIN002', 6, '13800000001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'COMPANY_ADMIN', 1);

-- 插入示例员工
INSERT INTO `employee` (`name`, `employee_no`, `org_id`, `phone`, `role`, `status`) VALUES
('张三', 'EMP001', 8, '13800000010', 'EMPLOYEE', 1),
('李四', 'EMP002', 8, '13800000011', 'EMPLOYEE', 1),
('王五', 'EMP003', 9, '13800000012', 'EMPLOYEE', 1);

-- 插入示例积分规则
INSERT INTO `point_rule` (`rule_name`, `category`, `point_value`, `rule_type`, `description`, `status`) VALUES
('优秀员工奖', '表彰奖励', 10, 'ADD', '月度优秀员工表彰', 1),
('创新贡献奖', '表彰奖励', 20, 'ADD', '提出创新建议并实施', 1),
('迟到', '考勤违纪', -5, 'DEDUCT', '工作日迟到', 1),
('旷工', '考勤违纪', -20, 'DEDUCT', '无故旷工', 1),
('任务完成优秀', '工作绩效', 15, 'ADD', '任务完成质量优秀', 1),
('客户投诉', '工作绩效', -15, 'DEDUCT', '因个人原因导致客户投诉', 1),
('团队协作突出', '团队贡献', 10, 'ADD', '在团队协作中表现突出', 1),
('违反规章制度', '纪律处分', -10, 'DEDUCT', '违反公司规章制度', 1);
