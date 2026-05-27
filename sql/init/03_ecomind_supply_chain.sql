SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ecomind`;

-- ----------------------------
-- 供应链模块 - 供应商信息表
-- ----------------------------
DROP TABLE IF EXISTS `supply_supplier`;
CREATE TABLE `supply_supplier` (
  `supplier_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '供应商ID',
  `supplier_code` varchar(64) NOT NULL COMMENT '供应商编码',
  `supplier_name` varchar(100) NOT NULL COMMENT '供应商名称',
  `supplier_type` char(1) DEFAULT '1' COMMENT '供应商类型（1原材料 2零部件 3物流 4服务 5其他）',
  `contact_name` varchar(50) DEFAULT '' COMMENT '联系人',
  `contact_phone` varchar(20) DEFAULT '' COMMENT '联系电话',
  `contact_email` varchar(50) DEFAULT '' COMMENT '联系邮箱',
  `address` varchar(200) DEFAULT '' COMMENT '地址',
  `credit_level` char(1) DEFAULT 'B' COMMENT '信用等级（A B C D）',
  `cooperation_status` char(1) DEFAULT '1' COMMENT '合作状态（0终止 1合作中 2潜在）',
  `carbon_rating` char(1) DEFAULT '' COMMENT '碳评级（A+ A B C D）',
  `carbon_score` decimal(5,2) DEFAULT '0.00' COMMENT '碳评分',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`supplier_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='供应商信息表';

-- ----------------------------
-- 供应链模块 - 采购订单表
-- ----------------------------
DROP TABLE IF EXISTS `supply_purchase_order`;
CREATE TABLE `supply_purchase_order` (
  `order_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_no` varchar(64) NOT NULL COMMENT '订单编号',
  `supplier_id` bigint(20) NOT NULL COMMENT '供应商ID',
  `order_date` date DEFAULT NULL COMMENT '订单日期',
  `delivery_date` date DEFAULT NULL COMMENT '预计交货日期',
  `total_amount` decimal(18,2) DEFAULT '0.00' COMMENT '订单总金额(元)',
  `currency` varchar(10) DEFAULT 'CNY' COMMENT '货币',
  `order_status` char(1) DEFAULT '0' COMMENT '订单状态（0待确认 1已确认 2已发货 3已收货 4已完成 5已取消）',
  `carbon_footprint` decimal(18,4) DEFAULT '0.0000' COMMENT '订单碳足迹(tCO2e)',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`order_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='采购订单表';

-- ----------------------------
-- 供应链模块 - 采购订单明细表
-- ----------------------------
DROP TABLE IF EXISTS `supply_purchase_order_item`;
CREATE TABLE `supply_purchase_order_item` (
  `item_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `order_id` bigint(20) NOT NULL COMMENT '订单ID',
  `material_code` varchar(64) DEFAULT '' COMMENT '物料编码',
  `material_name` varchar(100) DEFAULT '' COMMENT '物料名称',
  `specification` varchar(100) DEFAULT '' COMMENT '规格型号',
  `quantity` decimal(18,4) DEFAULT '0.0000' COMMENT '数量',
  `unit` varchar(20) DEFAULT '' COMMENT '单位',
  `unit_price` decimal(18,4) DEFAULT '0.0000' COMMENT '单价(元)',
  `total_price` decimal(18,2) DEFAULT '0.00' COMMENT '总价(元)',
  `carbon_factor` decimal(18,6) DEFAULT '0.000000' COMMENT '碳排放因子',
  `item_carbon` decimal(18,4) DEFAULT '0.0000' COMMENT '明细碳排放(tCO2e)',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`item_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='采购订单明细表';

-- ----------------------------
-- 供应链模块 - 物流跟踪表
-- ----------------------------
DROP TABLE IF EXISTS `supply_logistics`;
CREATE TABLE `supply_logistics` (
  `logistics_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '物流ID',
  `tracking_no` varchar(64) NOT NULL COMMENT '物流单号',
  `order_id` bigint(20) DEFAULT NULL COMMENT '关联订单ID',
  `transport_mode` char(1) DEFAULT '1' COMMENT '运输方式（1公路 2铁路 3水路 4航空 5管道）',
  `origin` varchar(100) DEFAULT '' COMMENT '起运地',
  `destination` varchar(100) DEFAULT '' COMMENT '目的地',
  `distance` decimal(10,2) DEFAULT '0.00' COMMENT '运输距离(km)',
  `cargo_weight` decimal(10,4) DEFAULT '0.0000' COMMENT '货物重量(吨)',
  `carbon_emission` decimal(18,4) DEFAULT '0.0000' COMMENT '运输碳排放(tCO2e)',
  `transport_status` char(1) DEFAULT '0' COMMENT '运输状态（0待发货 1运输中 2已到达 3已签收）',
  `start_time` datetime DEFAULT NULL COMMENT '起运时间',
  `end_time` datetime DEFAULT NULL COMMENT '到达时间',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`logistics_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='物流跟踪表';

-- ----------------------------
-- 供应链模块 - 产品碳足迹表
-- ----------------------------
DROP TABLE IF EXISTS `supply_product_carbon`;
CREATE TABLE `supply_product_carbon` (
  `product_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '产品ID',
  `product_code` varchar(64) NOT NULL COMMENT '产品编码',
  `product_name` varchar(100) NOT NULL COMMENT '产品名称',
  `category` varchar(50) DEFAULT '' COMMENT '产品类别',
  `specification` varchar(100) DEFAULT '' COMMENT '规格型号',
  `unit` varchar(20) DEFAULT '' COMMENT '计量单位',
  `carbon_footprint` decimal(18,6) DEFAULT '0.000000' COMMENT '单位产品碳足迹(kgCO2e/单位)',
  `lifecycle_stage` varchar(100) DEFAULT '' COMMENT '生命周期阶段',
  `cert_body` varchar(100) DEFAULT '' COMMENT '认证机构',
  `cert_no` varchar(64) DEFAULT '' COMMENT '认证编号',
  `cert_valid_date` date DEFAULT NULL COMMENT '认证有效期',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`product_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='产品碳足迹表';

SET FOREIGN_KEY_CHECKS = 1;
