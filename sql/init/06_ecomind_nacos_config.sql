SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Nacos 配置中心初始化
-- ----------------------------
CREATE DATABASE IF NOT EXISTS `ecomind_nacos`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE `ecomind_nacos`;

-- ----------------------------
-- config_info 配置信息表
-- ----------------------------
DROP TABLE IF EXISTS `config_info`;
CREATE TABLE `config_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `data_id` varchar(255) NOT NULL COMMENT 'data_id',
  `group_id` varchar(128) DEFAULT NULL COMMENT 'group_id',
  `content` longtext NOT NULL COMMENT 'content',
  `md5` varchar(32) DEFAULT NULL COMMENT 'md5',
  `gmt_create` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `gmt_modified` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
  `src_user` text COMMENT 'source user',
  `src_ip` varchar(50) DEFAULT NULL COMMENT 'source ip',
  `app_name` varchar(128) DEFAULT NULL COMMENT 'app_name',
  `tenant_id` varchar(128) DEFAULT '' COMMENT '租户字段',
  `c_desc` varchar(256) DEFAULT NULL COMMENT 'configuration description',
  `c_use` varchar(64) DEFAULT NULL COMMENT 'configuration usage',
  `effect` varchar(64) DEFAULT NULL COMMENT '配置生效的描述',
  `type` varchar(64) DEFAULT NULL COMMENT '配置的类型',
  `c_schema` text COMMENT '配置的模式',
  `encrypted_data_key` varchar(1024) NOT NULL DEFAULT '' COMMENT '密钥',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_configinfo_datagrouptenant` (`data_id`,`group_id`,`tenant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='config_info';

-- ----------------------------
-- 插入 Nacos 共享配置
-- ----------------------------
INSERT INTO `config_info` (`data_id`, `group_id`, `content`, `md5`, `gmt_create`, `gmt_modified`, `src_user`, `src_ip`, `app_name`, `tenant_id`, `c_desc`, `c_use`, `effect`, `type`, `c_schema`, `encrypted_data_key`) VALUES
('ecomind-common.yml', 'DEFAULT_GROUP', 'spring:\n  autoconfigure:\n    exclude: com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure\n\n# feign 配置\nfeign:\n  sentinel:\n    enabled: true\n  okhttp:\n    enabled: true\n  httpclient:\n    enabled: false\n  client:\n    config:\n      default:\n        connectTimeout: 10000\n        readTimeout: 10000\n  compression:\n    request:\n      enabled: true\n      min-request-size: 8192\n    response:\n      enabled: true\n\n# 暴露监控端点\nmanagement:\n  endpoints:\n    web:\n      exposure:\n        include: \'*\'\n\n# mybatis-plus 配置\nmybatis-plus:\n  global-config:\n    banner: false\n    db-config:\n      id-type: auto\n      logic-delete-field: delFlag\n      logic-delete-value: 2\n      logic-not-delete-value: 0\n  configuration:\n    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl\n    map-underscore-to-camel-case: true\n\n# knife4j 配置\nknife4j:\n  enable: true\n  setting:\n    language: zh_cn\n\n# 日志配置\nlogging:\n  level:\n    com.ecomind: debug\n    org.springframework.cloud: warn\n', 'ecomind-common-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '通用配置', 'null', 'null', 'yaml', '', ''),
('ecomind-gateway-dev.yml', 'DEFAULT_GROUP', 'spring:\n  cloud:\n    gateway:\n      discovery:\n        locator:\n          lowerCaseServiceId: true\n          enabled: true\n      routes:\n        # 认证中心\n        - id: ecomind-auth\n          uri: lb://ecomind-auth\n          predicates:\n            - Path=/auth/**\n          filters:\n            - StripPrefix=1\n        # 系统模块\n        - id: ecomind-system\n          uri: lb://ecomind-system\n          predicates:\n            - Path=/system/**\n          filters:\n            - StripPrefix=1\n        # 碳管理模块\n        - id: ecomind-carbon\n          uri: lb://ecomind-carbon\n          predicates:\n            - Path=/carbon/**\n          filters:\n            - StripPrefix=1\n        # 供应链模块\n        - id: ecomind-supply-chain\n          uri: lb://ecomind-supply-chain\n          predicates:\n            - Path=/supply/**\n          filters:\n            - StripPrefix=1\n        # AI报告模块\n        - id: ecomind-ai-report\n          uri: lb://ecomind-ai-report\n          predicates:\n            - Path=/ai/**\n          filters:\n            - StripPrefix=1\n        # 文件服务\n        - id: ecomind-file\n          uri: lb://ecomind-file\n          predicates:\n            - Path=/file/**\n          filters:\n            - StripPrefix=1\n\n# 安全配置\nsecurity:\n  captcha:\n    enabled: true\n    type: math\n  xss:\n    enabled: true\n    excludeUrls:\n      - /system/notice\n  ignore:\n    whites:\n      - /auth/logout\n      - /auth/login\n      - /auth/register\n      - /*/v2/api-docs\n      - /*/v3/api-docs\n      - /csrf\n\n# knife4j网关聚合配置\nspringdoc:\n  gatewayUrl: http://localhost:8080/${spring.application.name}\n  api-docs:\n    enabled: true\n  info:\n    title: ''EcoMind AI 网关接口文档''\n    description: ''企业级智能碳管理平台网关聚合接口''\n    contact:\n      name: EcoMind\n      url: https://ecomind.com\n', 'gateway-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '网关配置', 'null', 'null', 'yaml', '', ''),
('ecomind-system-dev.yml', 'DEFAULT_GROUP', '# spring配置\nspring:\n  datasource:\n    druid:\n      stat-view-servlet:\n        enabled: true\n        loginUsername: ecomind\n        loginPassword: Ecomind@2026\n    dynamic:\n      druid:\n        initial-size: 5\n        min-idle: 5\n        maxActive: 20\n        maxWait: 60000\n        connectTimeout: 30000\n        socketTimeout: 60000\n        timeBetweenEvictionRunsMillis: 60000\n        minEvictableIdleTimeMillis: 300000\n        validationQuery: SELECT 1\n        testWhileIdle: true\n        testOnBorrow: false\n        testOnReturn: false\n        poolPreparedStatements: true\n        maxPoolPreparedStatementPerConnectionSize: 20\n        filters: stat,slf4j\n        connectionProperties: druid.stat.mergeSql\\=true;druid.stat.slowSqlMillis\\=5000\n      datasource:\n        master:\n          driver-class-name: com.mysql.cj.jdbc.Driver\n          url: jdbc:mysql://localhost:3306/ecomind?useUnicode=true&characterEncoding=utf8mb4&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=GMT%2B8\n          username: ecomind\n          password: Ecomind@2026\n\n# mybatis配置\nmybatis-plus:\n  typeAliasesPackage: com.ecomind.system\n  mapperLocations: classpath:mapper/**/*.xml\n\n# springdoc配置\nspringdoc:\n  gatewayUrl: http://localhost:8080/${spring.application.name}\n  api-docs:\n    enabled: true\n  info:\n    title: ''系统模块接口文档''\n    description: ''系统管理模块接口描述''\n    contact:\n      name: EcoMind\n      url: https://ecomind.com\n', 'system-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '系统服务配置', 'null', 'null', 'yaml', '', ''),
('ecomind-auth-dev.yml', 'DEFAULT_GROUP', '# 认证中心配置\nspring:\n  data:\n    redis:\n      host: localhost\n      port: 6379\n\n# JWT配置\njwt:\n  secret: ecomind-jwt-secret-key-2026\n  expiration: 86400\n\n# OAuth2配置\nsecurity:\n  oauth2:\n    resource:\n      token-info-uri: http://localhost:9201/oauth/check_token\n', 'auth-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '认证中心配置', 'null', 'null', 'yaml', '', ''),
('ecomind-carbon-dev.yml', 'DEFAULT_GROUP', '# 碳管理模块配置\nspring:\n  datasource:\n    dynamic:\n      datasource:\n        master:\n          driver-class-name: com.mysql.cj.jdbc.Driver\n          url: jdbc:mysql://localhost:3306/ecomind?useUnicode=true&characterEncoding=utf8mb4&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=GMT%2B8\n          username: ecomind\n          password: Ecomind@2026\n\nmybatis-plus:\n  typeAliasesPackage: com.ecomind.carbon\n  mapperLocations: classpath:mapper/**/*.xml\n\n# 碳核算配置\ncarbon:\n  calculation:\n    default-standard: ISO14064\n    scope1-enabled: true\n    scope2-enabled: true\n    scope3-enabled: false\n  factor:\n    database-path: classpath:carbon-factors.xlsx\n', 'carbon-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '碳管理配置', 'null', 'null', 'yaml', '', ''),
('ecomind-supply-chain-dev.yml', 'DEFAULT_GROUP', '# 供应链模块配置\nspring:\n  datasource:\n    dynamic:\n      datasource:\n        master:\n          driver-class-name: com.mysql.cj.jdbc.Driver\n          url: jdbc:mysql://localhost:3306/ecomind?useUnicode=true&characterEncoding=utf8mb4&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=GMT%2B8\n          username: ecomind\n          password: Ecomind@2026\n\nmybatis-plus:\n  typeAliasesPackage: com.ecomind.supply\n  mapperLocations: classpath:mapper/**/*.xml\n\n# 供应链碳足迹配置\nsupply-chain:\n  carbon-footprint:\n    calculation-enabled: true\n    default-transport-factor: 0.062\n    include-upstream: true\n    include-downstream: false\n', 'supply-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '供应链配置', 'null', 'null', 'yaml', '', ''),
('ecomind-file-dev.yml', 'DEFAULT_GROUP', '# 文件服务配置\nfile:\n  domain: http://127.0.0.1:9300\n  path: D:/ecomind/uploadPath\n  prefix: /statics\n\n# Minio配置\nminio:\n  url: http://127.0.0.1:9000\n  accessKey: ecomind\n  secretKey: EcomindMinIO2026\n  bucketName: ecomind-files\n\n# 防盗链配置\nreferer:\n  enabled: false\n  allowed-domains: localhost,127.0.0.1\n', 'file-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '文件服务配置', 'null', 'null', 'yaml', '', ''),
('ecomind-notify-dev.yml', 'DEFAULT_GROUP', '# 消息通知配置\nspring:\n  mail:\n    host: smtp.example.com\n    username: noreply@ecomind.com\n    password: your-password\n    protocol: smtp\n    default-encoding: UTF-8\n\n# 短信配置（阿里云）\nsms:\n  aliyun:\n    accessKeyId: your-access-key-id\n    accessKeySecret: your-access-key-secret\n    signName: EcoMind\n\n# 企业微信配置\nwechat:\n  corp:\n    corpId: your-corp-id\n    agentId: your-agent-id\n    secret: your-secret\n', 'notify-md5', NOW(), NOW(), 'nacos', '127.0.0.1', '', '', '消息通知配置', 'null', 'null', 'yaml', '', '');

SET FOREIGN_KEY_CHECKS = 1;
