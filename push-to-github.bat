@echo off
cd /d c:\Users\Administrator\Desktop\lsdt\ecomind-ai

echo ========================================
echo   EcoMind AI - GitHub 推送指南
echo ========================================
echo.
echo [✓] 已完成：本地 Git 提交（149 个文件，15954 行代码）
echo [✓] 已完成：配置远程仓库地址
echo.
echo [!] 需要手动操作：
echo.
echo 步骤 1：在 GitHub 上创建仓库
echo   1. 打开浏览器访问：https://github.com/new
echo   2. 登录您的 GitHub 账号
echo   3. 填写仓库信息：
echo      - Repository name: ecomind-ai
echo      - Description: EcoMind AI - Enterprise Carbon Management Platform
echo      - 选择 Private（私有）或 Public（公开）
echo      - 不要勾选 "Add a README file"
echo   4. 点击 "Create repository"
echo.
echo 步骤 2：运行以下命令推送代码
echo   cd c:\Users\Administrator\Desktop\lsdt\ecomind-ai
echo   git branch -M main
echo   git push -u origin main
echo.
echo ========================================
echo   推送成功后访问：
echo   https://github.com/odgtke/ecomind-ai
echo ========================================
echo.
pause
