SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ecomind`;

-- ----------------------------
-- 文件管理 - 文件记录表
-- ----------------------------
DROP TABLE IF EXISTS `sys_file`;
CREATE TABLE `sys_file` (
  `file_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '文件ID',
  `file_name` varchar(200) NOT NULL COMMENT '文件名称',
  `original_name` varchar(200) DEFAULT '' COMMENT '原文件名',
  `file_suffix` varchar(20) DEFAULT '' COMMENT '文件后缀',
  `file_url` varchar(500) NOT NULL COMMENT '文件路径/URL',
  `file_size` bigint(20) DEFAULT '0' COMMENT '文件大小(字节)',
  `mime_type` varchar(100) DEFAULT '' COMMENT 'MIME类型',
  `storage_type` char(1) DEFAULT '1' COMMENT '存储类型（1本地 2MinIO 3阿里云OSS 4腾讯云COS）',
  `module` varchar(50) DEFAULT '' COMMENT '业务模块',
  `biz_id` varchar(64) DEFAULT '' COMMENT '业务ID',
  `download_count` int(11) DEFAULT '0' COMMENT '下载次数',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`file_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='文件记录表';

-- ----------------------------
-- 消息通知 - 消息模板表
-- ----------------------------
DROP TABLE IF EXISTS `notify_template`;
CREATE TABLE `notify_template` (
  `template_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '模板ID',
  `template_code` varchar(64) NOT NULL COMMENT '模板编码',
  `template_name` varchar(100) NOT NULL COMMENT '模板名称',
  `template_type` char(1) DEFAULT '1' COMMENT '模板类型（1短信 2邮件 3站内信 4企业微信 5钉钉）',
  `subject` varchar(200) DEFAULT '' COMMENT '消息主题',
  `content` text COMMENT '消息内容',
  `params` varchar(500) DEFAULT '' COMMENT '参数列表',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`template_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='消息模板表';

-- ----------------------------
-- 消息通知 - 消息记录表
-- ----------------------------
DROP TABLE IF EXISTS `notify_message`;
CREATE TABLE `notify_message` (
  `message_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '消息ID',
  `template_id` bigint(20) DEFAULT NULL COMMENT '模板ID',
  `message_type` char(1) DEFAULT '1' COMMENT '消息类型（1短信 2邮件 3站内信 4企业微信 5钉钉）',
  `receiver` varchar(200) NOT NULL COMMENT '接收人',
  `subject` varchar(200) DEFAULT '' COMMENT '消息主题',
  `content` text COMMENT '消息内容',
  `send_status` char(1) DEFAULT '0' COMMENT '发送状态（0待发送 1发送中 2发送成功 3发送失败）',
  `retry_count` int(2) DEFAULT '0' COMMENT '重试次数',
  `send_time` datetime DEFAULT NULL COMMENT '发送时间',
  `fail_reason` varchar(500) DEFAULT NULL COMMENT '失败原因',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`message_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='消息记录表';

-- ----------------------------
-- AI报告 - 报告生成任务表
-- ----------------------------
DROP TABLE IF EXISTS `ai_report_task`;
CREATE TABLE `ai_report_task` (
  `task_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `task_name` varchar(100) NOT NULL COMMENT '任务名称',
  `task_type` char(1) DEFAULT '1' COMMENT '任务类型（1碳排放报告 2ESG报告 3减排方案 4供应链分析 5其他）',
  `report_year` int(4) DEFAULT NULL COMMENT '报告年度',
  `org_id` bigint(20) DEFAULT NULL COMMENT '组织ID',
  `data_scope` varchar(200) DEFAULT '' COMMENT '数据范围',
  `task_status` char(1) DEFAULT '0' COMMENT '任务状态（0待执行 1执行中 2已完成 3执行失败）',
  `progress` int(3) DEFAULT '0' COMMENT '进度百分比',
  `report_file_id` bigint(20) DEFAULT NULL COMMENT '生成报告文件ID',
  `report_summary` text COMMENT '报告摘要',
  `ai_model` varchar(50) DEFAULT '' COMMENT '使用的AI模型',
  `prompt_tokens` int(11) DEFAULT '0' COMMENT '提示词Token数',
  `completion_tokens` int(11) DEFAULT '0' COMMENT '生成Token数',
  `error_msg` varchar(500) DEFAULT NULL COMMENT '错误信息',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`task_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='AI报告生成任务表';

-- ----------------------------
-- AI报告 - 报告内容快照表
-- ----------------------------
DROP TABLE IF EXISTS `ai_report_content`;
CREATE TABLE `ai_report_content` (
  `content_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '内容ID',
  `task_id` bigint(20) NOT NULL COMMENT '任务ID',
  `chapter_no` int(3) DEFAULT '1' COMMENT '章节编号',
  `chapter_title` varchar(100) DEFAULT '' COMMENT '章节标题',
  `chapter_content` longtext COMMENT '章节内容',
  `charts_data` text COMMENT '图表数据(JSON)',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`content_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='AI报告内容快照表';

SET FOREIGN_KEY_CHECKS = 1;
