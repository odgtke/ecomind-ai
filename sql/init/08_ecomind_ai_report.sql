SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ecomind`;

-- ----------------------------
-- AI报告 - 报告模板表
-- ----------------------------
DROP TABLE IF EXISTS `report_template`;
CREATE TABLE `report_template` (
  `template_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '模板ID',
  `template_code` varchar(50) NOT NULL COMMENT '模板编码',
  `template_name` varchar(100) NOT NULL COMMENT '模板名称',
  `standard_type` varchar(50) NOT NULL COMMENT '适用标准(GRI/TCFD/ISSB/CSRD/SEC/CBAM/ESG_CN)',
  `language` varchar(20) DEFAULT 'zh-CN' COMMENT '语言(zh-CN/en-US/ja-JP/fr-FR)',
  `template_content` longtext COMMENT '模板内容结构(JSON)',
  `version` varchar(20) DEFAULT '1.0' COMMENT '版本号',
  `description` varchar(500) DEFAULT '' COMMENT '模板描述',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`template_id`),
  UNIQUE KEY `uk_template_code` (`template_code`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='报告模板表';

-- ----------------------------
-- AI报告 - 报告数据填充记录表
-- ----------------------------
DROP TABLE IF EXISTS `report_data_fill`;
CREATE TABLE `report_data_fill` (
  `fill_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '填充ID',
  `task_id` bigint(20) NOT NULL COMMENT '关联任务ID(FK->ai_report_task)',
  `field_code` varchar(100) NOT NULL COMMENT '字段编码',
  `field_name` varchar(100) NOT NULL COMMENT '字段名称',
  `field_value` text COMMENT '字段值',
  `fill_source` varchar(50) DEFAULT 'system' COMMENT '填充来源(system自动/ai_estimate/AI估算/manual人工录入)',
  `confidence` decimal(5,2) DEFAULT '100.00' COMMENT '置信度(%)',
  `is_estimated` char(1) DEFAULT '0' COMMENT '是否为估算值(0否 1是)',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`fill_id`),
  KEY `idx_task_id` (`task_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='报告数据填充记录表';

-- ----------------------------
-- AI报告 - 报告审核记录表
-- ----------------------------
DROP TABLE IF EXISTS `report_review`;
CREATE TABLE `report_review` (
  `review_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '审核ID',
  `task_id` bigint(20) NOT NULL COMMENT '关联任务ID(FK->ai_report_task)',
  `review_status` char(1) DEFAULT '0' COMMENT '审核状态（0待审核 1审核中 2通过 3驳回）',
  `reviewer` varchar(64) DEFAULT '' COMMENT '审核人',
  `review_comment` varchar(500) DEFAULT '' COMMENT '审核意见',
  `compliance_score` decimal(5,2) DEFAULT '0.00' COMMENT '合规评分(0-100)',
  `missing_items` text COMMENT '缺失项列表(JSON)',
  `risk_items` text COMMENT '风险提示列表(JSON)',
  `review_time` datetime DEFAULT NULL COMMENT '审核时间',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`review_id`),
  KEY `idx_task_id` (`task_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='报告审核记录表';

-- ----------------------------
-- 初始化报告模板数据
-- ----------------------------
INSERT INTO `report_template` (`template_id`, `template_code`, `template_name`, `standard_type`, `language`, `template_content`, `version`, `description`, `status`, `create_by`, `create_time`) VALUES
(1, 'GRI-2024-CN', 'GRI 可持续发展报告标准', 'GRI', 'zh-CN', '{"chapters":[{"chapterNo":1,"title":"组织概况","fields":["orgName","orgSize","industry","locations"]},{"chapterNo":2,"title":"治理","fields":["governanceStructure","boardComposition","ethicsPolicy"]},{"chapterNo":3,"title":"环境","fields":["energyConsumption","ghgEmissions","waterUsage","wasteManagement"]},{"chapterNo":4,"title":"社会","fields":["employeeDiversity","healthSafety","communityImpact"]},{"chapterNo":5,"title":"经济指标","fields":["economicPerformance","antiCorruption","taxTransparency"]}]}', '2024', '全球报告倡议组织(GRI)可持续发展报告标准 2024版', '0', 'admin', NOW()),
(2, 'TCFD-2024-CN', 'TCFD 气候相关财务信息披露', 'TCFD', 'zh-CN', '{"chapters":[{"chapterNo":1,"title":"治理","fields":["climateGovernance","boardOversight","managementRole"]},{"chapterNo":2,"title":"战略","fields":["climateRisks","climateOpportunities","scenarioAnalysis","financialImpact"]},{"chapterNo":3,"title":"风险管理","fields":["riskIdentification","riskAssessment","riskManagement","integration"]},{"chapterNo":4,"title":"指标和目标","fields":["ghgEmissions","climateMetrics","targets","performance"]}]}', '2024', '气候相关财务信息披露工作组(TCFD)框架 2024版', '0', 'admin', NOW()),
(3, 'ISSB-2024-CN', 'ISSB 国际可持续发展准则', 'ISSB', 'zh-CN', '{"chapters":[{"chapterNo":1,"title":"治理","fields":["sustainabilityGovernance","oversightMechanism"]},{"chapterNo":2,"title":"战略","fields":["sustainabilityRisks","opportunities","businessModelImpact"]},{"chapterNo":3,"title":"风险管理","fields":["sustainabilityRiskProcess","riskIntegration"]},{"chapterNo":4,"title":"指标和目标","fields":["sustainabilityMetrics","targets","performanceTracking"]}]}', '2024', '国际可持续发展准则理事会(ISSB) IFRS S1/S2 标准', '0', 'admin', NOW()),
(4, 'ESG-CN-2024', '中国上市公司 ESG 报告', 'ESG_CN', 'zh-CN', '{"chapters":[{"chapterNo":1,"title":"公司治理","fields":["corporateGovernance","boardStructure","shareholderRights"]},{"chapterNo":2,"title":"环境责任","fields":["carbonEmission","energyEfficiency","pollutionControl","biodiversity"]},{"chapterNo":3,"title":"社会责任","fields":["employeeRights","productResponsibility","supplyChainManagement","communityContribution"]},{"chapterNo":4,"title":"技术创新","fields":["greenTechnology","digitalTransformation","innovationInvestment"]}]}', '2024', '中国沪深交易所上市公司ESG报告披露指引', '0', 'admin', NOW());

SET FOREIGN_KEY_CHECKS = 1;
