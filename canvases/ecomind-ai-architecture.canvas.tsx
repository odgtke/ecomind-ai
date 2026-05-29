import { Stack, Grid, H1, H2, H3, Text, Card, CardHeader, CardBody, Divider, Tag, Table, Stat } from 'qoder/canvas';

export default function EcoMindArchitecture() {
  return (
    <Stack gap={24}>
      <H1>EcoMind AI — 企业级智能碳管理平台架构</H1>
      
      {/* 核心统计 */}
      <Grid columns={4} gap={16}>
        <Stat value="8" label="微服务模块" />
        <Stat value="6" label="技术架构层" />
        <Stat value="5" label="数据存储引擎" />
        <Stat value="V1.0" label="当前版本" />
      </Grid>

      <Divider />

      {/* 架构分层展示 */}
      <H2>📐 六层技术架构</H2>

      {/* 第1层：前端接入层 */}
      <Card>
        <CardHeader>
          <Stack direction="row" gap={12} alignItems="center">
            <Text weight="bold">第 1 层：前端接入层 (Presentation Layer)</Text>
            <Tag tone="info">用户交互入口</Tag>
          </Stack>
        </CardHeader>
        <CardBody>
          <Grid columns={3} gap={12}>
            <Card size="small">
              <CardBody>
                <H3>EcoMind Web 管理后台</H3>
                <Text>Vue3 + Element Plus + TypeScript</Text>
                <Text size="small">企业管理、碳核算、报告生成</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>数据可视化大屏</H3>
                <Text>ECharts + D3.js</Text>
                <Text size="small">实时监控、CEO 仪表盘</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>供应商碳数据门户</H3>
                <Text>H5 / 独立站点</Text>
                <Text size="small">供应商自助填报碳数据</Text>
              </CardBody>
            </Card>
          </Grid>
        </CardBody>
      </Card>

      {/* 第2层：API网关层 */}
      <Card>
        <CardHeader>
          <Stack direction="row" gap={12} alignItems="center">
            <Text weight="bold">第 2 层：API 网关层 (Gateway Layer)</Text>
            <Tag tone="warning">统一入口</Tag>
          </Stack>
        </CardHeader>
        <CardBody>
          <Card size="small">
            <CardBody>
              <H3>Spring Cloud Gateway</H3>
              <Stack gap={8}>
                <Text>• 统一鉴权 (JWT Token)</Text>
                <Text>• 限流熔断 (Sentinel)</Text>
                <Text>• 路由转发 (动态路由)</Text>
                <Text>• 日志记录 (访问日志)</Text>
              </Stack>
              <Text size="small" tone="secondary">端口: 8080 | 部署: 2+ 副本高可用</Text>
            </CardBody>
          </Card>
        </CardBody>
      </Card>

      {/* 第3层：业务微服务层 */}
      <Card>
        <CardHeader>
          <Stack direction="row" gap={12} alignItems="center">
            <Text weight="bold">第 3 层：业务微服务层 (Business Services)</Text>
            <Tag tone="success">核心业务逻辑</Tag>
          </Stack>
        </CardHeader>
        <CardBody>
          <Table
            headers={['服务名称', '职责', '端口', '数据存储']}
            rows={[
              ['eco-auth', '用户认证、Token 管理、登录安全', '9200', 'MySQL + Redis'],
              ['eco-system', '用户、角色、菜单、字典、操作日志', '9201', 'MySQL + Redis'],
              ['eco-carbon', '碳核算核心、排放因子、能耗数据', '9202', 'MySQL + TimescaleDB + Redis'],
              ['eco-ai-report', 'AI 报告生成、合规审查、数据填充', '9203', 'MySQL + MinIO + Redis'],
              ['eco-supply-chain', '供应商管理、Scope 3 核算、催报', '9204', 'MySQL + Redis'],
              ['eco-visual', '数据可视化、报表、实时推送', '9205', 'MySQL + ClickHouse + Redis'],
              ['eco-file', '文件上传下载、分片上传、预览', '9206', 'MySQL + MinIO + Redis'],
              ['eco-notify', '消息通知、邮件、短信、企业微信', '9207', 'MySQL + Redis'],
            ]}
          />
        </CardBody>
      </Card>

      {/* 第4层：AI引擎层 */}
      <Card>
        <CardHeader>
          <Stack direction="row" gap={12} alignItems="center">
            <Text weight="bold">第 4 层：AI 引擎层 (AI Engine)</Text>
            <Tag tone="primary">智能核心</Tag>
          </Stack>
        </CardHeader>
        <CardBody>
          <Grid columns={4} gap={12}>
            <Card size="small">
              <CardBody>
                <H3>Python FastAPI</H3>
                <Text size="small">AI 服务 API 框架</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>LangChain</H3>
                <Text size="small">LLM 应用开发框架</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>RAG 知识库</H3>
                <Text size="small">政策法规向量检索</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>大语言模型</H3>
                <Text size="small">通义千问 / 文心一言</Text>
              </CardBody>
            </Card>
          </Grid>
        </CardBody>
      </Card>

      {/* 第5层：基础设施层 */}
      <Card>
        <CardHeader>
          <Stack direction="row" gap={12} alignItems="center">
            <Text weight="bold">第 5 层：基础设施层 (Infrastructure)</Text>
            <Tag tone="secondary">技术中间件</Tag>
          </Stack>
        </CardHeader>
        <CardBody>
          <Grid columns={5} gap={12}>
            <Card size="small">
              <CardBody>
                <H3>Nacos 2.3</H3>
                <Text size="small">服务注册发现</Text>
                <Text size="small">配置中心</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>Sentinel 1.8</H3>
                <Text size="small">熔断降级</Text>
                <Text size="small">流量控制</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>RocketMQ 5.2</H3>
                <Text size="small">分布式消息队列</Text>
                <Text size="small">异步解耦</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>Redis Cluster 7</H3>
                <Text size="small">分布式缓存</Text>
                <Text size="small">会话管理</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>XXL-Job 2.4</H3>
                <Text size="small">分布式任务调度</Text>
                <Text size="small">定时任务</Text>
              </CardBody>
            </Card>
          </Grid>
        </CardBody>
      </Card>

      {/* 第6层：数据持久层 */}
      <Card>
        <CardHeader>
          <Stack direction="row" gap={12} alignItems="center">
            <Text weight="bold">第 6 层：数据持久层 (Data Layer)</Text>
            <Tag tone="warning">数据存储</Tag>
          </Stack>
        </CardHeader>
        <CardBody>
          <Grid columns={5} gap={12}>
            <Card size="small">
              <CardBody>
                <H3>MySQL 8.0</H3>
                <Text size="small">主业务数据库</Text>
                <Text size="small">用户/企业/报告</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>TimescaleDB</H3>
                <Text size="small">时序数据存储</Text>
                <Text size="small">能耗/碳排数据</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>PostgreSQL + pgvector</H3>
                <Text size="small">向量数据库</Text>
                <Text size="small">RAG 知识库</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>ClickHouse 24</H3>
                <Text size="small">OLAP 分析</Text>
                <Text size="small">多维报表</Text>
              </CardBody>
            </Card>
            <Card size="small">
              <CardBody>
                <H3>MinIO</H3>
                <Text size="small">对象存储</Text>
                <Text size="small">报告文件/附件</Text>
              </CardBody>
            </Card>
          </Grid>
        </CardBody>
      </Card>

      <Divider />

      {/* 核心数据流 */}
      <H2>🔄 核心数据流</H2>

      <Grid columns={3} gap={16}>
        <Card>
          <CardHeader>
            <H3>碳核算数据流</H3>
          </CardHeader>
          <CardBody>
            <Stack gap={8}>
              <Text>1. 能耗数据录入 → eco-carbon</Text>
              <Text>2. 存储至 MySQL/TimescaleDB</Text>
              <Text>3. 碳核算引擎计算</Text>
              <Text>4. 核算结果生成</Text>
              <Text>5. eco-visual 仪表盘展示</Text>
            </Stack>
          </CardBody>
        </Card>

        <Card>
          <CardHeader>
            <H3>AI 报告生成流</H3>
          </CardHeader>
          <CardBody>
            <Stack gap={8}>
              <Text>1. 报告任务创建 → eco-ai-report</Text>
              <Text>2. 通过 RocketMQ 异步触发</Text>
              <Text>3. Python AI 服务处理</Text>
              <Text>4. LLM 生成报告内容</Text>
              <Text>5. MinIO 存储 → 用户下载</Text>
            </Stack>
          </CardBody>
        </Card>

        <Card>
          <CardHeader>
            <H3>供应链协同流</H3>
          </CardHeader>
          <CardBody>
            <Stack gap={8}>
              <Text>1. 供应商数据填报</Text>
              <Text>2. eco-supply-chain 处理</Text>
              <Text>3. eco-notify 发送催报通知</Text>
              <Text>4. 数据核验与评分</Text>
              <Text>5. Scope 3 核算整合</Text>
            </Stack>
          </CardBody>
        </Card>
      </Grid>

      <Divider />

      {/* 技术栈总结 */}
      <H2>🛠️ 技术栈总览</H2>

      <Grid columns={2} gap={16}>
        <Card>
          <CardHeader>
            <H3>后端技术栈</H3>
          </CardHeader>
          <CardBody>
            <Table
              headers={['技术', '版本', '用途']}
              rows={[
                ['Java', '17 LTS', '开发语言'],
                ['Spring Boot', '3.2.6', '基础框架'],
                ['Spring Cloud', '2023.0.1', '微服务框架'],
                ['Spring Cloud Alibaba', '2023.0.1.0', '阿里组件'],
                ['MyBatis-Plus', '3.5.x', 'ORM 框架'],
              ]}
            />
          </CardBody>
        </Card>

        <Card>
          <CardHeader>
            <H3>前端技术栈</H3>
          </CardHeader>
          <CardBody>
            <Table
              headers={['技术', '版本', '用途']}
              rows={[
                ['Vue.js', '3.4.x', '前端框架'],
                ['TypeScript', '5.4.x', '类型安全'],
                ['Element Plus', '2.7.x', 'UI 组件库'],
                ['Vite', '5.x', '构建工具'],
                ['ECharts', '5.5.x', '数据可视化'],
              ]}
            />
          </CardBody>
        </Card>

        <Card>
          <CardHeader>
            <H3>AI 技术栈</H3>
          </CardHeader>
          <CardBody>
            <Table
              headers={['技术', '版本', '用途']}
              rows={[
                ['Python', '3.11.x', 'AI 服务语言'],
                ['FastAPI', '0.111.x', 'API 框架'],
                ['LangChain', '0.2.x', 'LLM 应用框架'],
                ['通义千问/文心', 'API', '大语言模型'],
              ]}
            />
          </CardBody>
        </Card>

        <Card>
          <CardHeader>
            <H3>中间件技术栈</H3>
          </CardHeader>
          <CardBody>
            <Table
              headers={['技术', '版本', '用途']}
              rows={[
                ['MySQL', '8.0', '主数据库'],
                ['Redis', '7.x', '分布式缓存'],
                ['Nacos', '2.3.x', '注册配置中心'],
                ['RocketMQ', '5.2.x', '消息队列'],
                ['MinIO', '2024.x', '对象存储'],
              ]}
            />
          </CardBody>
        </Card>
      </Grid>

      <Divider />

      <Text size="small" tone="secondary">
        文档版本: V1.0 | 生成日期: 2026-05-28 | 基于 RuoYi-Cloud 微服务架构
      </Text>
    </Stack>
  );
}
