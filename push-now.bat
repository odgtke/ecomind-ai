@echo off
cd /d c:\Users\Administrator\Desktop\lsdt\ecomind-ai

echo ========================================
echo   EcoMind AI - 推送到 GitHub
echo ========================================
echo.

echo [1/2] 确保在 main 分支...
git branch -M main

echo.
echo [2/2] 推送代码到 GitHub...
echo 提示：如果要求输入用户名和密码：
echo   - Username: odgtke
echo   - Password: 使用 Personal Access Token（不是账号密码）
echo.
echo   如果没有 Token，请访问：https://github.com/settings/tokens
echo.

git push -u origin main

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo   推送成功！
    echo   访问：https://github.com/odgtke/ecomind-ai
    echo ========================================
) else (
    echo.
    echo ========================================
    echo   推送失败，请检查：
    echo   1. GitHub 仓库是否已创建？
    echo   2. 认证信息是否正确？
    echo   3. 网络是否正常？
    echo ========================================
)

echo.
pause
