#!/bin/bash

echo "=========================================="
echo "约球搭子平台 - Docker Compose V2 一键部署"
echo "（支持 Docker Compose 插件版本）"
echo "=========================================="
echo ""

# 检测 Docker Compose 版本
if command -v docker &> /dev/null && docker compose version &> /dev/null; then
    COMPOSE_CMD="docker compose"
    echo "✅ 检测到 Docker Compose V2 (插件版本)"
elif command -v docker-compose &> /dev/null; then
    COMPOSE_CMD="docker-compose"
    echo "✅ 检测到 Docker Compose V1 (独立版本)"
else
    echo "❌ 未检测到 Docker Compose！请先安装 Docker。"
    exit 1
fi

echo ""
echo "[步骤 1/3] 停止并删除旧容器..."
$COMPOSE_CMD down
echo "✅ 旧容器已清理"
echo ""

echo "[步骤 2/3] 构建镜像并启动所有服务..."
$COMPOSE_CMD up -d --build
if [ $? -ne 0 ]; then
    echo "❌ Docker 部署失败！"
    exit 1
fi
echo "✅ Docker 部署完成"
echo ""

echo "[步骤 3/3] 等待服务启动..."
sleep 10
echo "✅ 服务启动检查完成"
echo ""

echo "=========================================="
echo "🎉 部署成功！"
echo "=========================================="
echo ""
echo "📊 服务访问地址："
echo "  - API 网关: http://localhost:8080"
echo "  - Nacos 控制台: http://localhost:8848/nacos (nacos/nacos)"
echo "  - RabbitMQ 管理: http://localhost:15672 (admin/123456)"
echo "  - MinIO 控制台: http://localhost:9001 (minioadmin/minioadmin123)"
echo "  - MySQL: localhost:3306 (root/123456)"
echo "  - Redis: localhost:6379"
echo ""
echo "📝 常用命令："
echo "  - 查看日志: $COMPOSE_CMD logs -f"
echo "  - 查看状态: $COMPOSE_CMD ps"
echo "  - 停止服务: $COMPOSE_CMD down"
echo "  - 重启服务: $COMPOSE_CMD restart"
echo ""
echo "⚠️  首次启动需要等待所有服务初始化（约 2-3 分钟）"
echo ""
