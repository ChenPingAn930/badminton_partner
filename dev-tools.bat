@echo off
echo ========================================
echo 羽毛球平台 - 开发辅助脚本
echo ========================================

:menu
echo.
echo 请选择操作：
echo 1. 清理并编译项目
echo 2. 编译项目
echo 3. 安装到本地仓库
echo 4. 运行API服务
echo 5. 查看帮助
echo 0. 退出
echo.

set /p choice=请输入选项 (0-5): 

if "%choice%"=="1" goto clean_compile
if "%choice%"=="2" goto compile
if "%choice%"=="3" goto install
if "%choice%"=="4" goto run_api
if "%choice%"=="5" goto help
if "%choice%"=="0" goto exit

echo 无效选项，请重新选择
goto menu

:clean_compile
echo 正在清理并编译项目...
call mvn clean compile
if %errorlevel% equ 0 (
    echo 编译成功！
) else (
    echo 编译失败，请检查错误信息
)
pause
goto menu

:compile
echo 正在编译项目...
call mvn compile
if %errorlevel% equ 0 (
    echo 编译成功！
) else (
    echo 编译失败，请检查错误信息
)
pause
goto menu

:install
echo 正在安装到本地仓库...
call mvn clean install
if %errorlevel% equ 0 (
    echo 安装成功！
) else (
    echo 安装失败，请检查错误信息
)
pause
goto menu

:run_api
echo 正在启动API服务...
cd badminton-api
call mvn spring-boot:run
goto menu

:help
echo.
echo 开发说明：
echo 1. 本项目使用Maven多模块结构
echo 2. 推荐使用JDK 17进行开发
echo 3. 使用此脚本可以避免IDE兼容性问题
echo 4. 编译成功后可以在IDE中进行开发
echo 5. 如遇IDE编译错误，请使用Maven命令行
echo.
pause
goto menu

:exit
echo 再见！
exit /b 0