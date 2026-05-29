@echo off
echo ========================================
echo   EcoMind AI - 关闭所有服务
echo ========================================
echo.

echo [1/5] 检查并关闭 Java 进程（后端微服务）...
tasklist | findstr "java.exe" >nul 2>&1
if %errorlevel% equ 0 (
    echo 发现 Java 进程，正在关闭...
    taskkill /F /IM java.exe /T
    echo ✓ Java 进程已关闭
) else (
    echo ✓ 没有运行中的 Java 进程
)

echo.
echo [2/5] 检查并关闭 Node.js 进程（前端服务）...
tasklist | findstr "node.exe" >nul 2>&1
if %errorlevel% equ 0 (
    echo 发现 Node.js 进程，正在关闭...
    taskkill /F /IM node.exe /T
    echo ✓ Node.js 进程已关闭
) else (
    echo ✓ 没有运行中的 Node.js 进程
)

echo.
echo [3/5] 检查并关闭 Docker 容器...
docker ps -q >nul 2>&1
if %errorlevel% equ 0 (
    for /f "tokens=*" %%i in ('docker ps -q') do (
        echo 停止容器: %%i
        docker stop %%i
    )
    echo ✓ Docker 容器已停止
) else (
    echo ✓ 没有运行中的 Docker 容器
)

echo.
echo [4/5] 检查端口占用情况...
echo 后端端口 (8080, 8848, 9200-9302):
netstat -ano | findstr ":8080" | findstr "LISTENING"
netstat -ano | findstr ":8848" | findstr "LISTENING"
netstat -ano | findstr ":9200" | findstr "LISTENING"
netstat -ano | findstr ":9201" | findstr "LISTENING"
netstat -ano | findstr ":9202" | findstr "LISTENING"
netstat -ano | findstr ":9203" | findstr "LISTENING"
netstat -ano | findstr ":9204" | findstr "LISTENING"

echo.
echo 前端端口 (3000):
netstat -ano | findstr ":3000" | findstr "LISTENING"

echo.
echo [5/5] 清理临时文件...
if exist "ecomind-ui\node_modules\.vite" (
    del /q /s "ecomind-ui\node_modules\.vite" >nul 2>&1
    echo ✓ Vite 缓存已清理
)

echo.
echo ========================================
echo   服务关闭完成！
echo ========================================
echo.
echo 已关闭的服务：
echo   ✓ Java 后端微服务（网关、认证、系统、碳核算等）
echo   ✓ Node.js 前端开发服务器
echo   ✓ Docker 容器（如在使用）
echo   ✓ Vite 缓存
echo.
echo 如需重新启动服务，请运行：
echo   - 后端：start-all-services.bat
echo   - 前端：cd ecomind-ui ^&^& npm run dev
echo.
pause
