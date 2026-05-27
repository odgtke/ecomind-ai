SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ecomind`;

-- ----------------------------
-- 碳管理模块 - 排放源分类表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_emission_source`;
CREATE TABLE `carbon_emission_source` (
  `source_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '排放源ID',
  `source_code` varchar(64) NOT NULL COMMENT '排放源编码',
  `source_name` varchar(100) NOT NULL COMMENT '排放源名称',
  `source_type` char(1) DEFAULT '1' COMMENT '排放源类型（1固定燃烧 2移动燃烧 3工艺排放 4逸散排放 5间接排放）',
  `category_id` bigint(20) DEFAULT NULL COMMENT '所属分类ID',
  `unit` varchar(20) DEFAULT '' COMMENT '计量单位',
  `emission_factor` decimal(18,6) DEFAULT '0.000000' COMMENT '排放因子',
  `factor_source` varchar(200) DEFAULT '' COMMENT '排放因子来源',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`source_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳排放源表';

-- ----------------------------
-- 碳管理模块 - 排放数据记录表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_emission_data`;
CREATE TABLE `carbon_emission_data` (
  `data_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '数据ID',
  `source_id` bigint(20) NOT NULL COMMENT '排放源ID',
  `org_id` bigint(20) DEFAULT NULL COMMENT '组织/部门ID',
  `report_year` int(4) NOT NULL COMMENT '核算年度',
  `report_month` int(2) DEFAULT NULL COMMENT '核算月份',
  `activity_data` decimal(18,4) DEFAULT '0.0000' COMMENT '活动数据',
  `activity_unit` varchar(20) DEFAULT '' COMMENT '活动数据单位',
  `emission_factor` decimal(18,6) DEFAULT '0.000000' COMMENT '使用排放因子',
  `co2_emission` decimal(18,4) DEFAULT '0.0000' COMMENT 'CO2排放量(t)',
  `ch4_emission` decimal(18,4) DEFAULT '0.0000' COMMENT 'CH4排放量(tCO2e)',
  `n2o_emission` decimal(18,4) DEFAULT '0.0000' COMMENT 'N2O排放量(tCO2e)',
  `total_emission` decimal(18,4) DEFAULT '0.0000' COMMENT '总排放量(tCO2e)',
  `data_source` varchar(50) DEFAULT '' COMMENT '数据来源（1手工录入 2系统自动 3IoT采集 4文件导入）',
  `audit_status` char(1) DEFAULT '0' COMMENT '审核状态（0待审核 1已通过 2已驳回）',
  `audit_by` varchar(64) DEFAULT '' COMMENT '审核人',
  `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
  `audit_remark` varchar(500) DEFAULT NULL COMMENT '审核备注',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`data_id`),
  KEY `idx_carbon_emission_data_source` (`source_id`),
  KEY `idx_carbon_emission_data_year` (`report_year`),
  KEY `idx_carbon_emission_data_org` (`org_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳排放数据记录表';

-- ----------------------------
-- 碳管理模块 - 减排项目管理表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_reduction_project`;
CREATE TABLE `carbon_reduction_project` (
  `project_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '项目ID',
  `project_code` varchar(64) NOT NULL COMMENT '项目编码',
  `project_name` varchar(100) NOT NULL COMMENT '项目名称',
  `project_type` char(1) DEFAULT '1' COMMENT '项目类型（1能效提升 2清洁能源 3工艺改进 4碳汇 5其他）',
  `org_id` bigint(20) DEFAULT NULL COMMENT '负责部门ID',
  `responsible_user` varchar(64) DEFAULT '' COMMENT '负责人',
  `start_date` date DEFAULT NULL COMMENT '开始日期',
  `end_date` date DEFAULT NULL COMMENT '结束日期',
  `investment_amount` decimal(18,2) DEFAULT '0.00' COMMENT '投资金额(万元)',
  `expected_reduction` decimal(18,4) DEFAULT '0.0000' COMMENT '预计减排量(tCO2e)',
  `actual_reduction` decimal(18,4) DEFAULT '0.0000' COMMENT '实际减排量(tCO2e)',
  `project_status` char(1) DEFAULT '0' COMMENT '项目状态（0计划中 1进行中 2已完成 3已终止）',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`project_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳减排项目管理表';

-- ----------------------------
-- 碳管理模块 - 碳资产表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_asset`;
CREATE TABLE `carbon_asset` (
  `asset_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '资产ID',
  `asset_code` varchar(64) NOT NULL COMMENT '资产编码',
  `asset_name` varchar(100) NOT NULL COMMENT '资产名称',
  `asset_type` char(1) DEFAULT '1' COMMENT '资产类型（1CCER 2CER 3VER 4VCS 5GS 6其他）',
  `project_id` bigint(20) DEFAULT NULL COMMENT '关联减排项目ID',
  `total_quantity` decimal(18,4) DEFAULT '0.0000' COMMENT '总数量(tCO2e)',
  `available_quantity` decimal(18,4) DEFAULT '0.0000' COMMENT '可用数量(tCO2e)',
  `locked_quantity` decimal(18,4) DEFAULT '0.0000' COMMENT '锁定数量(tCO2e)',
  `issue_date` date DEFAULT NULL COMMENT '签发日期',
  `expiry_date` date DEFAULT NULL COMMENT '失效日期',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1冻结 2已注销）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`asset_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳资产表';

-- ----------------------------
-- 碳管理模块 - 碳交易记录表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_trade`;
CREATE TABLE `carbon_trade` (
  `trade_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '交易ID',
  `trade_no` varchar(64) NOT NULL COMMENT '交易编号',
  `trade_type` char(1) DEFAULT '1' COMMENT '交易类型（1买入 2卖出 3注销）',
  `asset_id` bigint(20) DEFAULT NULL COMMENT '碳资产ID',
  `trade_quantity` decimal(18,4) DEFAULT '0.0000' COMMENT '交易数量(tCO2e)',
  `trade_price` decimal(18,4) DEFAULT '0.0000' COMMENT '交易单价(元/tCO2e)',
  `total_amount` decimal(18,2) DEFAULT '0.00' COMMENT '交易总额(元)',
  `counterparty` varchar(100) DEFAULT '' COMMENT '交易对手',
  `trade_date` date DEFAULT NULL COMMENT '交易日期',
  `settlement_date` date DEFAULT NULL COMMENT '结算日期',
  `trade_status` char(1) DEFAULT '0' COMMENT '交易状态（0待确认 1已成交 2已结算 3已取消）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`trade_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳交易记录表';

-- ----------------------------
-- 碳管理模块 - 碳核查报告表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_verification`;
CREATE TABLE `carbon_verification` (
  `verification_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '核查ID',
  `report_no` varchar(64) NOT NULL COMMENT '报告编号',
  `report_year` int(4) NOT NULL COMMENT '报告年度',
  `org_id` bigint(20) DEFAULT NULL COMMENT '组织ID',
  `total_emission` decimal(18,4) DEFAULT '0.0000' COMMENT '总排放量(tCO2e)',
  `scope1_emission` decimal(18,4) DEFAULT '0.0000' COMMENT '范围1排放量(tCO2e)',
  `scope2_emission` decimal(18,4) DEFAULT '0.0000' COMMENT '范围2排放量(tCO2e)',
  `scope3_emission` decimal(18,4) DEFAULT '0.0000' COMMENT '范围3排放量(tCO2e)',
  `verification_body` varchar(100) DEFAULT '' COMMENT '核查机构',
  `verification_date` date DEFAULT NULL COMMENT '核查日期',
  `report_status` char(1) DEFAULT '0' COMMENT '报告状态（0草稿 1待审核 2已通过 3已驳回）',
  `file_url` varchar(200) DEFAULT '' COMMENT '报告文件URL',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`verification_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳核查报告表';

SET FOREIGN_KEY_CHECKS = 1;
