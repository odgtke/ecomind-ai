SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ecomind`;

-- ----------------------------
-- Phase 3: 碳核算引擎 - 企业信息表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_enterprise`;
CREATE TABLE `carbon_enterprise` (
  `enterprise_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '企业ID',
  `enterprise_name` varchar(100) NOT NULL COMMENT '企业名称',
  `enterprise_code` varchar(50) DEFAULT '' COMMENT '统一社会信用代码',
  `industry_type` varchar(50) DEFAULT '' COMMENT '行业类型',
  `region_code` varchar(20) DEFAULT '' COMMENT '地区编码',
  `address` varchar(255) DEFAULT '' COMMENT '详细地址',
  `contact_name` varchar(50) DEFAULT '' COMMENT '联系人',
  `contact_phone` varchar(20) DEFAULT '' COMMENT '联系电话',
  `legal_person` varchar(50) DEFAULT '' COMMENT '法人代表',
  `registered_capital` decimal(18,2) DEFAULT '0.00' COMMENT '注册资本(万元)',
  `employee_count` int(11) DEFAULT '0' COMMENT '员工人数',
  `scope1_boundary` text COMMENT 'Scope1排放边界说明',
  `scope2_boundary` text COMMENT 'Scope2排放边界说明',
  `scope3_boundary` text COMMENT 'Scope3排放边界说明',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`enterprise_id`),
  UNIQUE KEY `uk_enterprise_code` (`enterprise_code`),
  KEY `idx_industry_type` (`industry_type`),
  KEY `idx_region_code` (`region_code`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='企业信息表';

-- ----------------------------
-- Phase 3: 碳核算引擎 - 排放因子库表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_emission_factor`;
CREATE TABLE `carbon_emission_factor` (
  `factor_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '因子ID',
  `factor_code` varchar(50) NOT NULL COMMENT '因子编码',
  `factor_name` varchar(100) NOT NULL COMMENT '因子名称',
  `category` varchar(50) DEFAULT '' COMMENT '分类（电力/燃料/物料/运输等）',
  `sub_category` varchar(50) DEFAULT '' COMMENT '子分类',
  `scope_type` varchar(20) DEFAULT '' COMMENT '范围类型（Scope1/Scope2/Scope3）',
  `unit` varchar(50) DEFAULT '' COMMENT '单位（kgCO2e/kWh等）',
  `factor_value` decimal(18,8) DEFAULT '0.00000000' COMMENT '排放因子值',
  `source` varchar(100) DEFAULT '' COMMENT '数据来源（IPCC/EPA/生态环境部）',
  `region` varchar(50) DEFAULT '' COMMENT '适用地区',
  `year` int(11) DEFAULT '2024' COMMENT '因子年份',
  `uncertainty` decimal(5,2) DEFAULT '0.00' COMMENT '不确定性(%)',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`factor_id`),
  UNIQUE KEY `uk_factor_code` (`factor_code`),
  KEY `idx_category_region_year` (`category`, `region`, `year`),
  KEY `idx_scope_type` (`scope_type`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='排放因子库表';

-- ----------------------------
-- Phase 3: 碳核算引擎 - 能耗数据采集表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_energy_data`;
CREATE TABLE `carbon_energy_data` (
  `data_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '数据ID',
  `enterprise_id` bigint(20) NOT NULL COMMENT '企业ID',
  `source_id` bigint(20) DEFAULT NULL COMMENT '排放源ID',
  `data_source` varchar(50) DEFAULT 'manual' COMMENT '数据来源（manual手工/import导入/iot采集/api推送）',
  `source_device_id` varchar(100) DEFAULT '' COMMENT '数据源设备ID',
  `energy_type` varchar(30) NOT NULL COMMENT '能源类型（电力/天然气/柴油/汽油/热力/水/煤/生物质等）',
  `meter_reading` decimal(18,4) NOT NULL COMMENT '表计读数/消耗量',
  `unit` varchar(20) NOT NULL COMMENT '计量单位（kWh/m³/L/t等）',
  `reading_time` datetime NOT NULL COMMENT '读数时间',
  `batch_no` varchar(50) DEFAULT '' COMMENT '批次号（用于批量导入追溯）',
  `data_quality` char(1) DEFAULT '1' COMMENT '数据质量（1实测 2估算 3缺省）',
  `confidence` decimal(5,2) DEFAULT '100.00' COMMENT '置信度(%)',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1异常 2已驳回）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`data_id`),
  KEY `idx_enterprise_reading` (`enterprise_id`, `reading_time`),
  KEY `idx_energy_type` (`energy_type`),
  KEY `idx_batch_no` (`batch_no`),
  KEY `idx_source_id` (`source_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='能耗数据采集表';

-- ----------------------------
-- Phase 3: 碳核算引擎 - 碳核算结果汇总表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_calculation_result`;
CREATE TABLE `carbon_calculation_result` (
  `result_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '结果ID',
  `enterprise_id` bigint(20) NOT NULL COMMENT '企业ID',
  `scope_type` varchar(20) NOT NULL COMMENT 'Scope类型（Scope1/Scope2/Scope3）',
  `category` varchar(50) DEFAULT '' COMMENT '排放类别',
  `sub_category` varchar(50) DEFAULT '' COMMENT '子类别',
  `period_type` varchar(20) DEFAULT 'monthly' COMMENT '核算周期（daily/monthly/quarterly/yearly）',
  `period_start` date NOT NULL COMMENT '周期开始',
  `period_end` date NOT NULL COMMENT '周期结束',
  `activity_data` decimal(18,4) DEFAULT '0.0000' COMMENT '活动数据',
  `activity_unit` varchar(20) DEFAULT '' COMMENT '活动数据单位',
  `emission_factor` decimal(18,8) DEFAULT '0.00000000' COMMENT '使用排放因子',
  `factor_unit` varchar(50) DEFAULT '' COMMENT '排放因子单位',
  `co2_emission` decimal(18,4) DEFAULT '0.0000' COMMENT 'CO2排放量(tCO2e)',
  `ch4_emission` decimal(18,4) DEFAULT '0.0000' COMMENT 'CH4排放量(tCO2e)',
  `n2o_emission` decimal(18,4) DEFAULT '0.0000' COMMENT 'N2O排放量(tCO2e)',
  `total_co2e` decimal(18,4) DEFAULT '0.0000' COMMENT '总CO2当量(tCO2e)',
  `uncertainty` decimal(5,2) DEFAULT '0.00' COMMENT '不确定性(%)',
  `calculation_method` varchar(50) DEFAULT 'GHG_Protocol' COMMENT '核算方法学（GHG_Protocol/ISO14064）',
  `calculation_status` varchar(20) DEFAULT 'calculated' COMMENT '状态（pending/calculated/verified）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`result_id`),
  KEY `idx_enterprise_period` (`enterprise_id`, `period_start`, `period_end`),
  KEY `idx_scope_type` (`scope_type`),
  KEY `idx_category` (`category`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳核算结果汇总表';

-- ----------------------------
-- Phase 3: 碳核算引擎 - 碳核算结果明细表
-- ----------------------------
DROP TABLE IF EXISTS `carbon_calculation_detail`;
CREATE TABLE `carbon_calculation_detail` (
  `detail_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `result_id` bigint(20) NOT NULL COMMENT '核算结果ID',
  `energy_data_id` bigint(20) DEFAULT NULL COMMENT '关联能耗数据ID',
  `factor_id` bigint(20) DEFAULT NULL COMMENT '关联排放因子ID',
  `activity_value` decimal(18,4) DEFAULT '0.0000' COMMENT '活动水平数据',
  `emission_value` decimal(18,4) DEFAULT '0.0000' COMMENT '排放量(tCO2e)',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`detail_id`),
  KEY `idx_result_id` (`result_id`),
  KEY `idx_energy_data_id` (`energy_data_id`),
  KEY `idx_factor_id` (`factor_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='碳核算结果明细表';

SET FOREIGN_KEY_CHECKS = 1;
