#!/bin/bash

echo "========================================"
echo "约球搭子平台 - Docker Compose 一键部署"
echo "========================================"
echo ""

echo "[步骤 1/4] 清理旧的 Maven 构建..."
mvn clean
if [ $? -ne 0 ]; then
    echo "❌ Maven 清理失败！"
    exit 1
fi
echo "✅ Maven 清理完成"
echo ""

echo "[步骤 2/4] 构建所有微服务（跳过测试）..."
mvn package -DskipTests
if [ $? -ne 0 ]; then
    echo "❌ Maven 构建失败！"
    exit 1
fi
echo "✅ Maven 构建完成"
echo ""

echo "[步骤 3/4] 停止并删除旧容器..."
docker-compose down
echo "✅ 旧容器已清理"
echo ""

echo "[步骤 4/4] 构建镜像并启动所有服务..."
docker-compose up -d --build
if [ $? -ne 0 ]; then
    echo "❌ Docker 部署失败！"
    exit 1
fi
echo "✅ Docker 部署完成"
echo ""

echo "========================================"
echo "🎉 部署成功！"
echo "========================================"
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
echo "  - 查看日志: docker-compose logs -f"
echo "  - 查看状态: docker-compose ps"
echo "  - 停止服务: docker-compose down"
echo "  - 重启服务: docker-compose restart"
echo ""
echo "⚠️  首次启动需要等待所有服务初始化（约 1-2 分钟）"
echo ""
