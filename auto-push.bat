@echo off
cd /d c:\Users\Administrator\Desktop\lsdt\ecomind-ai

echo ========================================
echo   EcoMind AI - 自动推送到 GitHub
echo ========================================
echo.

echo [1/3] 检查 GitHub CLI 是否安装...
gh --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [!] GitHub CLI 未安装
    echo.
    echo 请先安装 GitHub CLI:
    echo   1. 访问 https://cli.github.com/
    echo   2. 下载并安装 Windows 版本
    echo   3. 重新运行此脚本
    echo.
    echo 或者手动创建仓库:
    echo   1. 访问 https://github.com/new
    echo   2. 创建名为 ecomind-ai 的仓库
    echo   3. 运行命令: git push -u origin main
    echo.
    pause
    exit /b
)

echo [✓] GitHub CLI 已安装
echo.

echo [2/3] 创建 GitHub 仓库...
gh repo create odgtke/ecomind-ai --private --description "EcoMind AI - Enterprise Carbon Management Platform" --source=. --remote=origin --push
if %errorlevel% neq 0 (
    echo [!] 仓库创建失败，可能已存在
    echo.
    echo 尝试直接推送...
    git branch -M main
    git push -u origin main
) else (
    echo [✓] 仓库创建成功
    echo.
    echo [3/3] 推送代码到 GitHub...
    git branch -M main
    git push -u origin main
)

echo.
echo ========================================
echo   完成！访问您的仓库:
echo   https://github.com/odgtke/ecomind-ai
echo ========================================
echo.
pause
