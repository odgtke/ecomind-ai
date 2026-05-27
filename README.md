# EcoMind AI - 企业级智能碳管理平台

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-8-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-3-green.svg)](https://vuejs.org/)

**EcoMind AI** 是一款面向中大型企业的 AI 原生碳管理 SaaS 平台，致力于通过人工智能技术简化企业碳核算流程、自动化合规报告生成、优化供应链碳数据管理，帮助企业高效应对全球 ESG 合规要求，实现科学碳减排目标。

> **产品口号：** "让碳管理更智能，让减排更有效"

---

## ✨ 核心特性

### 🤖 AI 原生能力
- **智能报告生成**：基于大语言模型，一键生成符合国际标准的 ESG/碳披露报告（GRI/TCFD/ISSB/CSRD/SEC）
- **数据智能填充**：NLP 自动解析供应商数据，填补 Scope 3 空白
- **减排路径推荐**：智能减排路径推荐，ROI 预测
- **数据异常检测**：AI 异常检测，自动识别数据录入错误

### 🌐 全球合规支持
- 一键生成多国合规报告（中/欧/美/日）
- 自动适配政策变化，实时更新披露模板
- 内置 CBAM 碳关税计算器

### 🔗 供应链协同
- 供应商碳数据门户，自动催报和核验
- 区块链数据溯源，确保数据不可篡改
- 供应商碳绩效评级和激励

### 💰 ROI 驱动
- 减排投资回报模拟器
- 绿色金融对接（绿色信贷、碳交易）
- 碳资产管理和交易建议

---

## 🏗️ 技术架构

### 后端技术栈
- **微服务框架**：Spring Cloud + Spring Boot 2.7
- **开发语言**：Java 8
- **数据库**：
  - MySQL 5.7（业务数据）
  - PostgreSQL 16 + TimescaleDB（时序数据）
  - Redis（缓存）
- **服务注册与配置**：Nacos
- **API 网关**：Spring Cloud Gateway
- **消息队列**：Apache Kafka
- **认证授权**：JWT + Spring Security

### 前端技术栈
- **框架**：Vue 3 + TypeScript
- **构建工具**：Vite
- **UI 组件库**：Ant Design Vue
- **状态管理**：Pinia
- **数据可视化**：ECharts + D3.js

### AI 技术栈
- **大语言模型**：通义千问 / 文心一言
- **NLP**：BERT 实体识别
- **时序预测**：Prophet + LSTM
- **异常检测**：Isolation Forest
- **优化算法**：线性规划

### 部署架构
- **容器化**：Docker + Docker Compose
- **云平台**：阿里云 / 华为云（绿色数据中心）
- **CI/CD**：GitHub Actions / Jenkins

---

## 📦 项目结构

```
ecomind-ai/
├── ecomind-gateway/          # API 网关服务
├── ecomind-auth/             # 认证授权服务
├── ecomind-system/           # 系统管理服务
├── ecomind-carbon/           # 碳核算服务（核心）
├── ecomind-supply-chain/     # 供应链协同服务
├── ecomind-ai-report/        # AI 报告生成服务
├── ecomind-file/             # 文件管理服务
├── ecomind-notify/           # 通知服务
├── ecomind-visual/           # 数据可视化服务
├── ecomind-common/           # 公共模块
│   ├── ecomind-common-core/      # 核心工具类
│   ├── ecomind-common-mybatis/   # MyBatis Plus 配置
│   ├── ecomind-common-redis/     # Redis 配置
│   └── ecomind-common-security/  # 安全工具
├── ecomind-api/              # API 接口定义
├── ecomind-ui/               # 前端应用
├── sql/                      # 数据库脚本
│   └── init/                     # 初始化脚本
├── docker-compose.yml        # Docker 编排文件
└── pom.xml                   # Maven 父 POM
```

---

## 🚀 快速开始

### 环境要求
- JDK 8+
- Maven 3.6+
- MySQL 5.7+
- PostgreSQL 16+
- Redis 6+
- Node.js 16+
- Docker & Docker Compose（可选）

### 方式一：Docker Compose 部署（推荐）

```bash
# 1. 克隆项目
git clone https://github.com/odgtke/ecomind-ai.git
cd ecomind-ai

# 2. 启动所有服务
docker-compose up -d

# 3. 访问应用
# 前端：http://localhost:3000
# 网关：http://localhost:8080
# Nacos：http://localhost:8848/nacos
```

### 方式二：本地开发部署

#### 1. 初始化数据库

```bash
# 创建数据库
mysql -u root -p < sql/init/01_ecomind_system.sql
mysql -u root -p < sql/init/02_ecomind_carbon.sql
mysql -u root -p < sql/init/03_ecomind_supply_chain.sql
mysql -u root -p < sql/init/04_ecomind_file_notify.sql
mysql -u root -p < sql/init/05_ecomind_init_data.sql
mysql -u root -p < sql/init/06_ecomind_nacos_config.sql
```

#### 2. 启动后端服务

```bash
# 编译项目
mvn clean install

# 启动 Nacos（服务注册与配置中心）
cd ecomind-visual
mvn spring-boot:run

# 启动网关
cd ecomind-gateway
mvn spring-boot:run

# 启动其他微服务（按顺序）
cd ecomind-auth && mvn spring-boot:run
cd ecomind-system && mvn spring-boot:run
cd ecomind-carbon && mvn spring-boot:run
# ... 其他服务
```

#### 3. 启动前端

```bash
cd ecomind-ui

# 安装依赖
npm install

# 启动开发服务器
npm run dev

# 访问 http://localhost:3000
```

---

## 📊 功能模块

### V1.0（MVP）
- ✅ 碳核算引擎（Scope 1/2）
- ✅ AI 合规报告生成器
- ✅ 数据可视化仪表盘

### V1.5
- 🔧 Scope 3 基础核算
- 🔧 ERP/MES 系统集成

### V2.0
- 📋 供应商碳数据门户
- 📋 AI 减排规划模拟器

### V2.5
- 💎 碳资产管理

---

## 🎯 应用场景

### 场景 1：AI 合规报告生成
```
输入：企业碳核算数据、文档、供应商数据
处理：数据提取 → 数据校验 → 内容生成 → 合规审查
输出：完整合规报告（PDF/Word/HTML）+ 数据缺失清单 + 合规风险提示
```

### 场景 2：供应链碳协同
```
供应商数据门户 → 智能催报 → 数据质量评分 → 区块链存证 → 供应商评级
```

### 场景 3：减排路径优化
```
设定减排目标 → 多情景模拟 → AI 优化建议 → ROI 计算 → 执行追踪
```

---

## 📈 客户价值

| 指标 | 使用前 | 使用后 | 提升幅度 |
|------|--------|--------|---------|
| 碳盘查周期 | 3-6 个月 | 1-2 周 | 缩短 80%+ |
| 数据准确率 | 70-80% | 95%+ | 提升 15-25% |
| 报告编制成本 | ¥50万-¥200万 | ¥5万-¥20万 | 降低 70%+ |
| Scope 3 覆盖率 | <30% | 80%+ | 提升 50%+ |

---

## 📖 文档

- [产品文档](./EcoMind_AI_产品文档.md)
- [技术架构设计文档](./EcoMind_AI_技术架构设计文档.md)
- [技能应用指南](./EcoMind_AI_技能应用指南.md)

---

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 提交 Pull Request

---

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

---

## 📞 联系我们

- **GitHub Issues**: https://github.com/odgtke/ecomind-ai/issues
- **Email**: admin@ecomind.ai

---

## 🌟 Star History

如果这个项目对您有帮助，请给我们一个 ⭐️！

---

**Made with ❤️ by EcoMind AI Team**
