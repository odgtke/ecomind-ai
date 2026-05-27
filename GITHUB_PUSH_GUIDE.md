# EcoMind AI - GitHub 推送指南

## ✅ 已完成的工作

### 1. Git 仓库初始化
- [x] 初始化 Git 仓库
- [x] 配置用户信息（Admin <admin@example.com>）
- [x] 添加所有项目文件（149 个文件）
- [x] 创建初始提交（15954 行代码）
- [x] 添加 README.md 文档
- [x] 配置远程仓库地址：`https://github.com/odgtke/ecomind-ai.git`

### 2. 提交记录
```
commit 48e6607 - Add README and documentation
commit c836d0c - Initial commit: EcoMind AI carbon management platform
```

### 3. 项目统计
- **文件数**：152 个
- **代码行数**：16000+ 行
- **模块数**：11 个微服务模块
- **技术栈**：Spring Cloud + Vue 3 + AI

---

## 🚀 推送到 GitHub 的操作步骤

### 方案一：使用 GitHub CLI（推荐，自动化）

#### 步骤 1：安装 GitHub CLI

1. 访问 https://cli.github.com/
2. 下载 Windows 版本安装程序
3. 运行安装程序
4. 打开新的命令行窗口，验证安装：
   ```bash
   gh --version
   ```

#### 步骤 2：登录 GitHub

```bash
gh auth login
```

按提示操作：
- 选择 GitHub.com
- 选择 HTTPS 协议
- 选择 Authenticate with a browser
- 浏览器会自动打开，授权登录

#### 步骤 3：运行自动推送脚本

```bash
cd c:\Users\Administrator\Desktop\lsdt\ecomind-ai
auto-push.bat
```

脚本会自动：
1. 检查 GitHub CLI 是否安装
2. 创建 GitHub 仓库（如果不存在）
3. 推送代码到 GitHub

---

### 方案二：手动创建仓库（无需安装额外工具）

#### 步骤 1：在 GitHub 上创建仓库

1. 打开浏览器，访问：**https://github.com/new**
2. 确保已登录您的 GitHub 账号（odgtke）
3. 填写仓库信息：
   - **Repository name**：`ecomind-ai`
   - **Description**：`EcoMind AI - Enterprise Carbon Management Platform`
   - **Visibility**：选择 Private（私有）或 Public（公开）
   - ⚠️ **不要勾选** "Add a README file"、".gitignore"、"Choose a license"
4. 点击 **"Create repository"** 按钮

#### 步骤 2：推送代码

打开命令行，执行以下命令：

```bash
cd c:\Users\Administrator\Desktop\lsdt\ecomind-ai

# 重命名分支为 main
git branch -M main

# 推送代码到 GitHub
git push -u origin main
```

#### 步骤 3：验证推送成功

访问您的仓库：**https://github.com/odgtke/ecomind-ai**

您应该能看到：
- ✅ README.md 文件
- ✅ 所有项目文件夹
- ✅ 提交历史（2 个 commits）

---

## 🔐 认证方式

### 方式 1：GitHub CLI（推荐）
```bash
gh auth login
```

### 方式 2：Personal Access Token（PAT）

如果推送时要求输入密码，请使用 Personal Access Token：

1. 访问：https://github.com/settings/tokens
2. 点击 "Generate new token" → "Generate new token (classic)"
3. 设置：
   - **Note**：`EcoMind AI Push`
   - **Expiration**：选择有效期（建议 90 days）
   - **Scopes**：勾选 `repo`（完整仓库权限）
4. 点击 "Generate token"
5. **重要**：复制并保存生成的 Token（只显示一次）

推送时使用 Token 作为密码：
```bash
Username: odgtke
Password: <粘贴您的 Personal Access Token>
```

### 方式 3：SSH Key

1. 生成 SSH 密钥：
   ```bash
   ssh-keygen -t ed25519 -C "admin@example.com"
   ```

2. 添加 SSH 密钥到 GitHub：
   - 复制公钥：`cat ~/.ssh/id_ed25519.pub`
   - 访问：https://github.com/settings/keys
   - 点击 "New SSH key"
   - 粘贴公钥并保存

3. 修改远程仓库地址为 SSH：
   ```bash
   git remote set-url origin git@github.com:odgtke/ecomind-ai.git
   ```

---

## 📋 推送后检查清单

- [ ] 访问 https://github.com/odgtke/ecomind-ai
- [ ] 确认 README.md 显示正常
- [ ] 确认所有文件夹和文件都存在
- [ ] 确认提交历史有 2 个 commits
- [ ] 检查是否有敏感信息（密码、密钥等）泄露

---

## 🔧 常见问题

### Q1: 推送失败 "repository not found"

**原因**：GitHub 仓库还未创建

**解决方案**：
- 方案一：使用 `auto-push.bat` 脚本自动创建
- 方案二：手动在 GitHub 上创建仓库（见上方步骤）

### Q2: 推送失败 "Authentication failed"

**原因**：认证信息不正确

**解决方案**：
1. 使用 Personal Access Token 代替密码
2. 或者运行 `gh auth login` 重新认证
3. 清除缓存的凭据：
   ```bash
   git credential-manager uninstall
   ```

### Q3: 推送失败 "branch already exists"

**原因**：远程已有 main 分支

**解决方案**：
```bash
# 强制推送（谨慎使用，会覆盖远程分支）
git push -f origin main
```

### Q4: 文件大小限制

Git 对单个文件有大小限制（通常 100MB）。

**解决方案**：
```bash
# 安装 Git LFS
git lfs install

# 追踪大文件
git lfs track "*.zip"
git lfs track "*.jar"

# 重新提交
git add .
git commit -m "Add large files with LFS"
```

### Q5: 推送了敏感信息怎么办？

**立即行动**：
1. 修改密码/密钥
2. 从 Git 历史中删除：
   ```bash
   git filter-branch --force --index-filter \
   "git rm --cached --ignore-unmatch <文件路径>" \
   --prune-empty --tag-name-filter cat -- --all
   ```
3. 强制推送：
   ```bash
   git push -f origin main
   ```

---

## 📊 项目信息

### 仓库地址
- **GitHub**: https://github.com/odgtke/ecomind-ai

### 技术栈
- **后端**: Spring Cloud + Spring Boot 2.7 + Java 8
- **前端**: Vue 3 + TypeScript + Vite + Ant Design Vue
- **数据库**: MySQL + PostgreSQL + TimescaleDB + Redis
- **AI**: 通义千问/文心一言 + BERT + Prophet

### 微服务模块
| 模块 | 说明 | 端口 |
|------|------|------|
| ecomind-gateway | API 网关 | 8080 |
| ecomind-auth | 认证服务 | 9200 |
| ecomind-system | 系统管理 | 9201 |
| ecomind-carbon | 碳核算（核心） | 9202 |
| ecomind-supply-chain | 供应链协同 | 9203 |
| ecomind-ai-report | AI 报告生成 | 9204 |
| ecomind-file | 文件管理 | 9300 |
| ecomind-notify | 通知服务 | 9301 |
| ecomind-visual | 数据可视化 | 9302 |

---

## 🎯 下一步计划

### 推送成功后

1. **完善仓库设置**
   - 添加 Topics：`carbon-management`, `esg`, `ai`, `spring-cloud`, `vue3`
   - 设置分支保护规则（保护 main 分支）
   - 配置 GitHub Actions（CI/CD）

2. **添加文档**
   - CONTRIBUTING.md（贡献指南）
   - CHANGELOG.md（更新日志）
   - LICENSE（开源许可证）

3. **配置自动化**
   - GitHub Actions 自动构建
   - 代码质量检查（SonarQube）
   - 自动化测试

4. **团队协作**
   - 添加协作者
   - 设置 Issue 模板
   - 设置 Pull Request 模板

---

## 📞 需要帮助？

如果您在推送过程中遇到问题：

1. 查看本指南的"常见问题"部分
2. 访问 GitHub 官方文档：https://docs.github.com/
3. 提交 Issue：https://github.com/odgtke/ecomind-ai/issues

---

## ✅ 快速命令参考

```bash
# 查看提交历史
git log --oneline

# 查看当前状态
git status

# 查看远程仓库
git remote -v

# 拉取最新代码
git pull origin main

# 推送代码
git push origin main

# 查看分支
git branch -a
```

---

**祝您推送顺利！🚀**
