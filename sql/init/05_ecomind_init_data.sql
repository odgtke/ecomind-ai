SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `ecomind`;

-- ----------------------------
-- 初始化部门数据
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '绿色低碳集团', 0, '管理员', '15888888888', 'admin@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '管理中心', 1, '管理员', '15888888888', 'admin@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '碳管理部门', 2, '碳管理专员', '15888888888', 'carbon@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (103, 100, '0,100', '供应链部门', 3, '供应链专员', '15888888888', 'supply@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (104, 100, '0,100', '研发中心', 4, '研发主管', '15888888888', 'rd@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '财务部', 1, '财务主管', '15888888888', 'finance@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '人力资源部', 2, 'HR主管', '15888888888', 'hr@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (107, 102, '0,100,102', '碳核算组', 1, '核算专员', '15888888888', 'audit@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '碳交易组', 2, '交易专员', '15888888888', 'trade@ecomind.com', '0', '0', 'admin', NOW(), '', NULL);

-- ----------------------------
-- 初始化岗位数据
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '首席执行官', 1, '0', 'admin', NOW(), '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'cto', '首席技术官', 2, '0', 'admin', NOW(), '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'cso', '首席可持续发展官', 3, '0', 'admin', NOW(), '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'manager', '部门经理', 4, '0', 'admin', NOW(), '', NULL, '');
INSERT INTO `sys_post` VALUES (5, 'specialist', '专员', 5, '0', 'admin', NOW(), '', NULL, '');

-- ----------------------------
-- 初始化角色数据
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, 1, 1, 1, '0', '0', 'admin', NOW(), '', NULL, '拥有所有权限');
INSERT INTO `sys_role` VALUES (2, '碳管理专员', 'carbon_manager', 2, 2, 1, 1, '0', '0', 'admin', NOW(), '', NULL, '碳排放数据管理');
INSERT INTO `sys_role` VALUES (3, '供应链专员', 'supply_manager', 3, 3, 1, 1, '0', '0', 'admin', NOW(), '', NULL, '供应链管理');
INSERT INTO `sys_role` VALUES (4, '普通用户', 'common', 4, 4, 1, 1, '0', '0', 'admin', NOW(), '', NULL, '普通用户权限');
INSERT INTO `sys_role` VALUES (5, '审计员', 'auditor', 5, 2, 1, 1, '0', '0', 'admin', NOW(), '', NULL, '数据审核权限');

-- ----------------------------
-- 初始化用户数据
-- ----------------------------
-- 密码：admin123 （BCrypt加密）
INSERT INTO `sys_user` VALUES (1, 101, 'admin', '系统管理员', '00', 'admin@ecomind.com', '13800138000', '0', '', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '0', '0', '127.0.0.1', NOW(), NOW(), 'admin', NOW(), '', NULL, '超级管理员');
INSERT INTO `sys_user` VALUES (2, 107, 'carbon', '碳管理专员', '00', 'carbon@ecomind.com', '13800138001', '0', '', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '0', '0', '127.0.0.1', NOW(), NOW(), 'admin', NOW(), '', NULL, '碳管理用户');
INSERT INTO `sys_user` VALUES (3, 103, 'supply', '供应链专员', '00', 'supply@ecomind.com', '13800138002', '1', '', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '0', '0', '127.0.0.1', NOW(), NOW(), 'admin', NOW(), '', NULL, '供应链用户');
INSERT INTO `sys_user` VALUES (4, 105, 'audit', '审计员', '00', 'audit@ecomind.com', '13800138003', '0', '', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '0', '0', '127.0.0.1', NOW(), NOW(), 'admin', NOW(), '', NULL, '审计用户');

-- ----------------------------
-- 初始化用户角色关联
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);
INSERT INTO `sys_user_role` VALUES (3, 3);
INSERT INTO `sys_user_role` VALUES (4, 5);

-- ----------------------------
-- 初始化用户岗位关联
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 5);
INSERT INTO `sys_user_post` VALUES (3, 5);
INSERT INTO `sys_user_post` VALUES (4, 5);

-- ----------------------------
-- 初始化菜单数据
-- ----------------------------
-- 系统管理
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 1, 'system', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'el-icon-setting', 'admin', NOW(), '', NULL, '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '用户管理', 1, 1, 'user', 'system/user/index', NULL, '', 1, 0, 'C', '0', '0', 'system:user:list', 'el-icon-user', 'admin', NOW(), '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (3, '角色管理', 1, 2, 'role', 'system/role/index', NULL, '', 1, 0, 'C', '0', '0', 'system:role:list', 'el-icon-s-custom', 'admin', NOW(), '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (4, '菜单管理', 1, 3, 'menu', 'system/menu/index', NULL, '', 1, 0, 'C', '0', '0', 'system:menu:list', 'el-icon-menu', 'admin', NOW(), '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (5, '部门管理', 1, 4, 'dept', 'system/dept/index', NULL, '', 1, 0, 'C', '0', '0', 'system:dept:list', 'el-icon-office-building', 'admin', NOW(), '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (6, '岗位管理', 1, 5, 'post', 'system/post/index', NULL, '', 1, 0, 'C', '0', '0', 'system:post:list', 'el-icon-suitcase', 'admin', NOW(), '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (7, '字典管理', 1, 6, 'dict', 'system/dict/index', NULL, '', 1, 0, 'C', '0', '0', 'system:dict:list', 'el-icon-collection', 'admin', NOW(), '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (8, '参数管理', 1, 7, 'config', 'system/config/index', NULL, '', 1, 0, 'C', '0', '0', 'system:config:list', 'el-icon-s-operation', 'admin', NOW(), '', NULL, '参数管理菜单');
INSERT INTO `sys_menu` VALUES (9, '通知公告', 1, 8, 'notice', 'system/notice/index', NULL, '', 1, 0, 'C', '0', '0', 'system:notice:list', 'el-icon-bell', 'admin', NOW(), '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (10, '操作日志', 1, 9, 'operlog', 'system/operlog/index', NULL, '', 1, 0, 'C', '0', '0', 'system:operlog:list', 'el-icon-document', 'admin', NOW(), '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (11, '登录日志', 1, 10, 'logininfor', 'system/logininfor/index', NULL, '', 1, 0, 'C', '0', '0', 'system:logininfor:list', 'el-icon-document-checked', 'admin', NOW(), '', NULL, '登录日志菜单');

-- 碳管理
INSERT INTO `sys_menu` VALUES (100, '碳管理', 0, 2, 'carbon', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'el-icon-s-data', 'admin', NOW(), '', NULL, '碳管理目录');
INSERT INTO `sys_menu` VALUES (101, '排放源管理', 100, 1, 'emissionSource', 'carbon/emissionSource/index', NULL, '', 1, 0, 'C', '0', '0', 'carbon:source:list', 'el-icon-s-grid', 'admin', NOW(), '', NULL, '排放源管理菜单');
INSERT INTO `sys_menu` VALUES (102, '排放数据录入', 100, 2, 'emissionData', 'carbon/emissionData/index', NULL, '', 1, 0, 'C', '0', '0', 'carbon:data:list', 'el-icon-edit-outline', 'admin', NOW(), '', NULL, '排放数据录入菜单');
INSERT INTO `sys_menu` VALUES (103, '减排项目', 100, 3, 'reductionProject', 'carbon/reductionProject/index', NULL, '', 1, 0, 'C', '0', '0', 'carbon:project:list', 'el-icon-s-claim', 'admin', NOW(), '', NULL, '减排项目菜单');
INSERT INTO `sys_menu` VALUES (104, '碳资产管理', 100, 4, 'carbonAsset', 'carbon/carbonAsset/index', NULL, '', 1, 0, 'C', '0', '0', 'carbon:asset:list', 'el-icon-coin', 'admin', NOW(), '', NULL, '碳资产管理菜单');
INSERT INTO `sys_menu` VALUES (105, '碳交易', 100, 5, 'carbonTrade', 'carbon/carbonTrade/index', NULL, '', 1, 0, 'C', '0', '0', 'carbon:trade:list', 'el-icon-s-finance', 'admin', NOW(), '', NULL, '碳交易菜单');
INSERT INTO `sys_menu` VALUES (106, '核查报告', 100, 6, 'verification', 'carbon/verification/index', NULL, '', 1, 0, 'C', '0', '0', 'carbon:verification:list', 'el-icon-document-copy', 'admin', NOW(), '', NULL, '核查报告菜单');

-- 供应链管理
INSERT INTO `sys_menu` VALUES (200, '供应链管理', 0, 3, 'supply', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'el-icon-s-shop', 'admin', NOW(), '', NULL, '供应链管理目录');
INSERT INTO `sys_menu` VALUES (201, '供应商管理', 200, 1, 'supplier', 'supply/supplier/index', NULL, '', 1, 0, 'C', '0', '0', 'supply:supplier:list', 'el-icon-truck', 'admin', NOW(), '', NULL, '供应商管理菜单');
INSERT INTO `sys_menu` VALUES (202, '采购订单', 200, 2, 'purchaseOrder', 'supply/purchaseOrder/index', NULL, '', 1, 0, 'C', '0', '0', 'supply:order:list', 'el-icon-s-order', 'admin', NOW(), '', NULL, '采购订单菜单');
INSERT INTO `sys_menu` VALUES (203, '物流跟踪', 200, 3, 'logistics', 'supply/logistics/index', NULL, '', 1, 0, 'C', '0', '0', 'supply:logistics:list', 'el-icon-map-location', 'admin', NOW(), '', NULL, '物流跟踪菜单');
INSERT INTO `sys_menu` VALUES (204, '产品碳足迹', 200, 4, 'productCarbon', 'supply/productCarbon/index', NULL, '', 1, 0, 'C', '0', '0', 'supply:product:list', 'el-icon-s-marketing', 'admin', NOW(), '', NULL, '产品碳足迹菜单');

-- AI报告
INSERT INTO `sys_menu` VALUES (300, 'AI智能报告', 0, 4, 'aiReport', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'el-icon-s-opportunity', 'admin', NOW(), '', NULL, 'AI智能报告目录');
INSERT INTO `sys_menu` VALUES (301, '报告生成', 300, 1, 'reportTask', 'ai/reportTask/index', NULL, '', 1, 0, 'C', '0', '0', 'ai:report:list', 'el-icon-magic-stick', 'admin', NOW(), '', NULL, '报告生成菜单');
INSERT INTO `sys_menu` VALUES (302, '报告历史', 300, 2, 'reportHistory', 'ai/reportHistory/index', NULL, '', 1, 0, 'C', '0', '0', 'ai:history:list', 'el-icon-time', 'admin', NOW(), '', NULL, '报告历史菜单');

-- 系统监控
INSERT INTO `sys_menu` VALUES (400, '系统监控', 0, 5, 'monitor', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'el-icon-monitor', 'admin', NOW(), '', NULL, '系统监控目录');
INSERT INTO `sys_menu` VALUES (401, '在线用户', 400, 1, 'online', 'monitor/online/index', NULL, '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'el-icon-view', 'admin', NOW(), '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (402, '服务监控', 400, 2, 'server', 'monitor/server/index', NULL, '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'el-icon-cpu', 'admin', NOW(), '', NULL, '服务监控菜单');

-- ----------------------------
-- 初始化角色菜单关联（超级管理员拥有所有菜单）
-- ----------------------------
INSERT INTO `sys_role_menu` SELECT 1, menu_id FROM sys_menu;

-- 碳管理专员权限
INSERT INTO `sys_role_menu` VALUES (2, 100);
INSERT INTO `sys_role_menu` VALUES (2, 101);
INSERT INTO `sys_role_menu` VALUES (2, 102);
INSERT INTO `sys_role_menu` VALUES (2, 103);
INSERT INTO `sys_role_menu` VALUES (2, 104);
INSERT INTO `sys_role_menu` VALUES (2, 105);
INSERT INTO `sys_role_menu` VALUES (2, 106);
INSERT INTO `sys_role_menu` VALUES (2, 300);
INSERT INTO `sys_role_menu` VALUES (2, 301);
INSERT INTO `sys_role_menu` VALUES (2, 302);
INSERT INTO `sys_role_menu` VALUES (2, 400);
INSERT INTO `sys_role_menu` VALUES (2, 402);

-- 供应链专员权限
INSERT INTO `sys_role_menu` VALUES (3, 200);
INSERT INTO `sys_role_menu` VALUES (3, 201);
INSERT INTO `sys_role_menu` VALUES (3, 202);
INSERT INTO `sys_role_menu` VALUES (3, 203);
INSERT INTO `sys_role_menu` VALUES (3, 204);
INSERT INTO `sys_role_menu` VALUES (3, 300);
INSERT INTO `sys_role_menu` VALUES (3, 301);
INSERT INTO `sys_role_menu` VALUES (3, 302);
INSERT INTO `sys_role_menu` VALUES (3, 400);
INSERT INTO `sys_role_menu` VALUES (3, 402);

-- 审计员权限
INSERT INTO `sys_role_menu` VALUES (5, 100);
INSERT INTO `sys_role_menu` VALUES (5, 102);
INSERT INTO `sys_role_menu` VALUES (5, 106);
INSERT INTO `sys_role_menu` VALUES (5, 200);
INSERT INTO `sys_role_menu` VALUES (5, 202);
INSERT INTO `sys_role_menu` VALUES (5, 300);
INSERT INTO `sys_role_menu` VALUES (5, 302);

-- ----------------------------
-- 初始化字典类型
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', NOW(), '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', NOW(), '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统是否', 'sys_yes_no', '0', 'admin', NOW(), '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (4, '通知类型', 'sys_notice_type', '0', 'admin', NOW(), '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (5, '通知状态', 'sys_notice_status', '0', 'admin', NOW(), '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (6, '排放源类型', 'carbon_source_type', '0', 'admin', NOW(), '', NULL, '排放源类型列表');
INSERT INTO `sys_dict_type` VALUES (7, '碳资产类型', 'carbon_asset_type', '0', 'admin', NOW(), '', NULL, '碳资产类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '交易类型', 'carbon_trade_type', '0', 'admin', NOW(), '', NULL, '碳交易类型列表');
INSERT INTO `sys_dict_type` VALUES (9, '项目状态', 'carbon_project_status', '0', 'admin', NOW(), '', NULL, '减排项目状态列表');
INSERT INTO `sys_dict_type` VALUES (10, '运输方式', 'supply_transport_mode', '0', 'admin', NOW(), '', NULL, '物流运输方式列表');

-- ----------------------------
-- 初始化字典数据
-- ----------------------------
-- 用户性别
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', NOW(), '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', NOW(), '', NULL, '性别未知');

-- 菜单状态
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', NOW(), '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', NOW(), '', NULL, '隐藏菜单');

-- 系统是否
INSERT INTO `sys_dict_data` VALUES (6, 1, '是', 'Y', 'sys_yes_no', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '是');
INSERT INTO `sys_dict_data` VALUES (7, 2, '否', 'N', 'sys_yes_no', '', '', 'N', '0', 'admin', NOW(), '', NULL, '否');

-- 通知类型
INSERT INTO `sys_dict_data` VALUES (8, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'N', '0', 'admin', NOW(), '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (9, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', NOW(), '', NULL, '公告');

-- 通知状态
INSERT INTO `sys_dict_data` VALUES (10, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', NOW(), '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (11, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', NOW(), '', NULL, '关闭状态');

-- 排放源类型
INSERT INTO `sys_dict_data` VALUES (12, 1, '固定燃烧', '1', 'carbon_source_type', '', 'primary', 'Y', '0', 'admin', NOW(), '', NULL, '固定燃烧排放');
INSERT INTO `sys_dict_data` VALUES (13, 2, '移动燃烧', '2', 'carbon_source_type', '', 'success', 'N', '0', 'admin', NOW(), '', NULL, '移动燃烧排放');
INSERT INTO `sys_dict_data` VALUES (14, 3, '工艺排放', '3', 'carbon_source_type', '', 'warning', 'N', '0', 'admin', NOW(), '', NULL, '工艺过程排放');
INSERT INTO `sys_dict_data` VALUES (15, 4, '逸散排放', '4', 'carbon_source_type', '', 'info', 'N', '0', 'admin', NOW(), '', NULL, '逸散排放');
INSERT INTO `sys_dict_data` VALUES (16, 5, '间接排放', '5', 'carbon_source_type', '', '', 'N', '0', 'admin', NOW(), '', NULL, '间接排放（电力/热力）');

-- 碳资产类型
INSERT INTO `sys_dict_data` VALUES (17, 1, 'CCER', '1', 'carbon_asset_type', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '国家核证自愿减排量');
INSERT INTO `sys_dict_data` VALUES (18, 2, 'CER', '2', 'carbon_asset_type', '', '', 'N', '0', 'admin', NOW(), '', NULL, '核证减排量');
INSERT INTO `sys_dict_data` VALUES (19, 3, 'VER', '3', 'carbon_asset_type', '', '', 'N', '0', 'admin', NOW(), '', NULL, '自愿减排量');
INSERT INTO `sys_dict_data` VALUES (20, 4, 'VCS', '4', 'carbon_asset_type', '', '', 'N', '0', 'admin', NOW(), '', NULL, '核证碳标准');
INSERT INTO `sys_dict_data` VALUES (21, 5, 'GS', '5', 'carbon_asset_type', '', '', 'N', '0', 'admin', NOW(), '', NULL, '黄金标准');
INSERT INTO `sys_dict_data` VALUES (22, 6, '其他', '6', 'carbon_asset_type', '', '', 'N', '0', 'admin', NOW(), '', NULL, '其他类型');

-- 交易类型
INSERT INTO `sys_dict_data` VALUES (23, 1, '买入', '1', 'carbon_trade_type', '', 'success', 'N', '0', 'admin', NOW(), '', NULL, '买入碳资产');
INSERT INTO `sys_dict_data` VALUES (24, 2, '卖出', '2', 'carbon_trade_type', '', 'danger', 'N', '0', 'admin', NOW(), '', NULL, '卖出碳资产');
INSERT INTO `sys_dict_data` VALUES (25, 3, '注销', '3', 'carbon_trade_type', '', 'warning', 'N', '0', 'admin', NOW(), '', NULL, '注销碳资产');

-- 项目状态
INSERT INTO `sys_dict_data` VALUES (26, 1, '计划中', '0', 'carbon_project_status', '', 'info', 'N', '0', 'admin', NOW(), '', NULL, '项目计划中');
INSERT INTO `sys_dict_data` VALUES (27, 2, '进行中', '1', 'carbon_project_status', '', 'primary', 'N', '0', 'admin', NOW(), '', NULL, '项目进行中');
INSERT INTO `sys_dict_data` VALUES (28, 3, '已完成', '2', 'carbon_project_status', '', 'success', 'N', '0', 'admin', NOW(), '', NULL, '项目已完成');
INSERT INTO `sys_dict_data` VALUES (29, 4, '已终止', '3', 'carbon_project_status', '', 'danger', 'N', '0', 'admin', NOW(), '', NULL, '项目已终止');

-- 运输方式
INSERT INTO `sys_dict_data` VALUES (30, 1, '公路', '1', 'supply_transport_mode', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '公路运输');
INSERT INTO `sys_dict_data` VALUES (31, 2, '铁路', '2', 'supply_transport_mode', '', '', 'N', '0', 'admin', NOW(), '', NULL, '铁路运输');
INSERT INTO `sys_dict_data` VALUES (32, 3, '水路', '3', 'supply_transport_mode', '', '', 'N', '0', 'admin', NOW(), '', NULL, '水路运输');
INSERT INTO `sys_dict_data` VALUES (33, 4, '航空', '4', 'supply_transport_mode', '', '', 'N', '0', 'admin', NOW(), '', NULL, '航空运输');
INSERT INTO `sys_dict_data` VALUES (34, 5, '管道', '5', 'supply_transport_mode', '', '', 'N', '0', 'admin', NOW(), '', NULL, '管道运输');

-- ----------------------------
-- 初始化参数配置
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', NOW(), '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', 'admin123', 'Y', 'admin', NOW(), '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', NOW(), '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号登录-验证码开关', 'sys.account.captchaEnabled', 'true', 'Y', 'admin', NOW(), '', NULL, '是否开启登录验证码（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号登录-验证码类型', 'sys.account.captchaType', 'math', 'Y', 'admin', NOW(), '', NULL, '验证码类型（math数学计算 char字符验证）');
INSERT INTO `sys_config` VALUES (6, '碳管理-默认核算年份', 'carbon.defaultYear', '2026', 'N', 'admin', NOW(), '', NULL, '默认碳核算年份');
INSERT INTO `sys_config` VALUES (7, '碳管理-排放因子版本', 'carbon.factorVersion', '2024', 'N', 'admin', NOW(), '', NULL, '排放因子数据库版本');
INSERT INTO `sys_config` VALUES (8, '系统-文件上传路径', 'sys.file.uploadPath', '/data/ecomind/upload', 'N', 'admin', NOW(), '', NULL, '文件上传基础路径');
INSERT INTO `sys_config` VALUES (9, 'AI报告-默认模型', 'ai.report.defaultModel', 'gpt-4', 'N', 'admin', NOW(), '', NULL, 'AI报告生成默认使用的模型');
INSERT INTO `sys_config` VALUES (10, '系统-API限流阈值', 'sys.api.rateLimit', '1000', 'N', 'admin', NOW(), '', NULL, 'API每分钟限流次数');

-- ----------------------------
-- 初始化通知公告
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '绿色低碳智慧管理平台上线通知', '1', '绿色低碳智慧管理平台正式上线！平台涵盖碳排放核算、减排项目管理、碳资产管理、供应链碳足迹追踪、AI智能报告等核心功能，助力企业实现碳中和目标。', '0', 'admin', NOW(), '', NULL, '系统上线公告');
INSERT INTO `sys_notice` VALUES (2, '碳排放数据录入截止日期提醒', '1', '请各位部门碳管理专员在每月5日前完成上月碳排放数据的录入与审核工作，确保碳核算数据的及时性与准确性。', '0', 'admin', NOW(), '', NULL, '数据录入提醒');

SET FOREIGN_KEY_CHECKS = 1;
