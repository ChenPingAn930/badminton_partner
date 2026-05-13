# 🐳 Docker Compose 部署指南

## 📋 前置要求

- Docker Desktop 20.10+
- Docker Compose 2.0+
- Maven 3.6+
- JDK 17

---

## 🚀 一键部署（推荐）

### Windows
```powershell
.\deploy.bat
```

### Linux/Mac
```bash
chmod +x deploy.sh
./deploy.sh
```

---

## 📦 手动部署步骤

### 1. 构建所有微服务
```bash
mvn clean package -DskipTests
```

### 2. 启动所有服务
```bash
docker-compose up -d
```

### 3. 查看服务状态
```bash
docker-compose ps
```

### 4. 查看日志
```bash
# 查看所有服务日志
docker-compose logs -f

# 查看特定服务日志
docker-compose logs -f user-service
docker-compose logs -f gateway
```

---

## 🌐 服务访问地址

| 服务 | 地址 | 账号/密码 |
|------|------|-----------|
| **API 网关** | http://localhost:8080 | - |
| **Nacos 控制台** | http://localhost:8848/nacos | nacos/nacos |
| **RabbitMQ 管理** | http://localhost:15672 | admin/123456 |
| **MinIO 控制台** | http://localhost:9001 | minioadmin/minioadmin123 |
| **MySQL** | localhost:3306 | root/123456 |
| **Redis** | localhost:6379 | 无密码 |

---

## 🔧 常用命令

### 停止服务
```bash
docker-compose down
```

### 重启服务
```bash
docker-compose restart
```

### 重启单个服务
```bash
docker-compose restart user-service
```

### 停止并删除数据卷（⚠️ 会清除所有数据）
```bash
docker-compose down -v
```

### 重新构建并启动
```bash
docker-compose up -d --build
```

### 进入容器内部
```bash
docker exec -it badminton-user-service sh
docker exec -it badminton-mysql mysql -uroot -p123456
```

---

## ⚙️ 配置说明

### 修改环境变量

编辑 `.env` 文件：

```env
# 数据库密码
MYSQL_ROOT_PASSWORD=your_password

# RabbitMQ 账号
RABBITMQ_USER=admin
RABBITMQ_PASSWORD=your_password

# MinIO 账号
MINIO_ACCESS_KEY=minioadmin
MINIO_SECRET_KEY=your_secret

# JWT 配置
JWT_SECRET=your_jwt_secret
JWT_EXPIRATION=86400000
```

修改后重新启动：
```bash
docker-compose down
docker-compose up -d
```

---

## 🗄️ 数据库初始化

### 方式一：自动初始化（推荐）

将 SQL 脚本放在 `init-sql` 目录下，首次启动时会自动执行：

```
init-sql/
├── badminton_user.sql
├── badminton_court.sql
├── badminton_game.sql
├── badminton_order.sql
└── nacos_config.sql
```

### 方式二：手动导入

```bash
# 进入 MySQL 容器
docker exec -it badminton-mysql mysql -uroot -p123456

# 在 MySQL 命令行中执行
source /docker-entrypoint-initdb.d/badminton_user.sql;
```

---

## 🔍 故障排查

### 1. 服务启动失败

```bash
# 查看具体服务的日志
docker-compose logs user-service

# 查看最近 100 行日志
docker-compose logs --tail=100 user-service
```

### 2. 端口被占用

修改 `docker-compose.yml` 中的端口映射：
```yaml
ports:
  - "8091:8081"  # 将宿主机的 8091 映射到容器的 8081
```

### 3. 内存不足

调整 Dockerfile 中的 JVM 参数：
```dockerfile
ENV JAVA_OPTS="-Xms256m -Xmx512m -XX:+UseG1GC"
```

### 4. Nacos 启动慢

Nacos 首次启动需要初始化数据库，可能需要 1-2 分钟。其他服务会自动等待 Nacos 就绪。

### 5. 检查健康状态

```bash
docker inspect --format='{{.State.Health.Status}}' badminton-mysql
docker inspect --format='{{.State.Health.Status}}' badminton-redis
docker inspect --format='{{.State.Health.Status}}' badminton-nacos
```

---

## ☁️ 部署到云服务器

### 1. 准备服务器

确保服务器已安装：
- Docker
- Docker Compose

### 2. 上传项目

```bash
# 方式一：Git 克隆
git clone <your-repo-url>
cd badminton-platform_badminton-platform

# 方式二：SCP 上传
scp -r badminton-platform_badminton-platform user@server:/path/to/
```

### 3. 修改配置

编辑 `.env` 文件，设置生产环境的密码和密钥。

### 4. 执行部署

```bash
chmod +x deploy.sh
./deploy.sh
```

### 5. 配置防火墙

开放必要端口：
```bash
# 只开放网关端口（推荐）
ufw allow 8080/tcp

# 或者开放所有端口（不推荐）
ufw allow 8080:8848/tcp
```

### 6. 配置域名和 HTTPS（可选）

使用 Nginx 反向代理网关，并配置 SSL 证书。

---

## 📊 监控和维护

### 查看资源使用
```bash
docker stats
```

### 备份数据
```bash
# 备份 MySQL
docker exec badminton-mysql mysqldump -uroot -p123456 --all-databases > backup.sql

# 备份 Redis
docker cp badminton-redis:/data/dump.rdb ./dump.rdb

# 备份 MinIO 数据
docker cp badminton-minio:/data ./minio-backup
```

### 清理无用镜像
```bash
docker image prune -a
```

---

## 🎯 架构说明

```
┌─────────────────────────────────────────────┐
│              Docker Network                  │
│                                              │
│  Client → Gateway (8080)                    │
│                ↓                             │
│    ┌──────────┼──────────┬──────────┐       │
│    ↓          ↓          ↓          ↓       │
│  User      Court      Game      Order       │
│  (8081)    (8082)    (8083)    (8084)       │
│                ↓                             │
│         Notification (8085)                 │
│                                              │
│  ┌──────────────────────────────────┐       │
│  ↓        ↓         ↓        ↓      │       │
│ MySQL   Redis   RabbitMQ   MinIO    │       │
│                                      │       │
│  Nacos (注册中心 + 配置中心)          │       │
└─────────────────────────────────────────────┘
```

---

## 💡 提示

1. **首次启动较慢**：需要下载基础镜像和初始化数据库，请耐心等待 2-3 分钟
2. **开发环境**：建议使用 IDEA 直接运行，方便调试
3. **测试/生产环境**：使用 Docker Compose 部署
4. **数据安全**：生产环境务必修改默认密码
5. **日志管理**：建议配置日志轮转，避免磁盘占满

---

**祝你部署顺利！** 🎉
