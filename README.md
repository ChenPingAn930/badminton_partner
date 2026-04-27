# 约球搭子平台 - 后端项目
## 📖 项目效果图
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.x-brightgreen.svg)](https://spring.io/projects/spring-boot)

![屏幕截图 2026-03-23 164512.png](doc/屏幕截图%202026-03-23%20164512.png)
![屏幕截图 2026-03-23 164525.png](doc/屏幕截图%202026-03-23%20164525.png)
![屏幕截图 2026-03-23 164538.png](doc/屏幕截图%202026-03-23%20164538.png)
![屏幕截图 2026-03-23 164550.png](doc/屏幕截图%202026-03-23%20164550.png)
![屏幕截图 2026-03-23 164555.png](doc/屏幕截图%202026-03-23%20164555.png)
![屏幕截图 2026-03-23 164732.png](doc/屏幕截图%202026-03-23%20164732.png)
![屏幕截图 2026-03-23 164804.png](doc/屏幕截图%202026-03-23%20164804.png)

## 📖 项目简介

**约球搭子平台**是一个面向羽毛球爱好者的**约球社交 + 场馆预约**O2O 平台后端项目。项目采用 SpringBoot + MyBatis-Plus + Maven 多模块架构，实现了用户管理、约球发布与加入、场馆查询与预订、订单管理、实时通知等核心功能。

> **项目定位**：纯用户端（C 端）后端服务，已完成核心业务逻辑开发

### ✨ 核心功能

- 👤 **用户系统**：注册登录、个人信息管理、在线状态追踪
- 🏸 **约球社交**：发布约球、加入约球、退出/取消约球、约球列表查询
- 🏟️ **场馆预约**：球馆查询、场地可用性查看、场地预订
- 📝 **订单管理**：创建订单、锁单机制、订单查询
- 🔔 **消息通知**：WebSocket 实时推送、离线消息存储、已读未读管理

## 🛠️ 技术栈

### 核心技术
- **基础框架**：Spring Boot 2.7.x
- **ORM 框架**：MyBatis-Plus 3.5.x（使用 XML 映射）
- **构建工具**：Maven 3.6+（多模块管理）
- **数据库**：MySQL 8.0

### 中间件
- **缓存**：Redis
- **消息队列**：RabbitMQ
- **对象存储**：MinIO

### 安全与认证
- **JWT 认证**：io.jsonwebtoken/jjwt 0.11.5
- **密码加密**：BCrypt

### 实时通信
- **WebSocket**：Spring WebSocket（心跳机制、在线状态管理）

### 工具库
- Lombok、commons-lang3、FastJSON、PageHelper 分页

### API 文档
- Knife4j（Swagger 增强）

## 📁 模块架构与功能关系

### 模块依赖关系图
```
┌─────────────────────────────────────────────────────┐
│              badminton-api (统一入口)                │
│         配置管理、多环境支持 (admin/client)          │
└──────────────────┬──────────────────────────────────┘
                   │
        ┌──────────┴──────────┐
        │                     │
┌───────▼────────┐   ┌────────▼────────┐
│ badminton-admin│   │ badminton-client│
│   (管理端)      │   │    (C 端)        │
│               │   │ 10 个 Controller │
│               │   │ - UserController │
│               │   │ - GameController │
│               │   │ - CourtController│
│               │   │ - OrderController│
│               │   │ - Notification...│
└───────────────┘   └────────┬────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
┌───────▼────────┐   ┌───────▼────────┐   ┌───────▼────────┐
│ 公共服务模块   │   │  业务服务模块   │   │  基础设施模块   │
│                │   │                │   │                │
│ common-core    │   │ service-user   │   │ common-database│
│ common-security│   │ service-game   │   │ common-redis   │
│ common-minio   │   │ service-court  │   │ common-rabbitmq│
└────────────────┘   │ service-order  │   └────────────────┘
                     │ service-notif. │
                     └────────────────┘
```

### 各模块职责详解

#### 1️⃣ **badminton-api** - 统一 API 入口层
**职责**：应用启动入口、配置文件管理
**内容**：
- `application.yml` - 公共配置
- `application-admin.yml` - 管理端配置
- `application-client.yml` - C 端配置
**端口**：
- C 端：8080
- 管理端：8081

---

#### 2️⃣ **badminton-client** - C 端控制器层
**职责**：接收 HTTP 请求、参数校验、调用 Service、返回响应
**已实现的 Controller**：

| Controller | 路径前缀 | 功能描述 |
|-----------|---------|---------|
| [`UserController`](badminton-client/src/main/java/com/badminton/client/controller/UserController.java) | `/client/v1/user` | 用户登录、注册、信息管理、密码修改、我的预约 |
| [`GameController`](badminton-client/src/main/java/com/badminton/client/controller/GameController.java) | `/client/v1/game/invite` | 约球列表、详情、发布、加入、取消、退出 |
| [`CourtController`](badminton-client/src/main/java/com/badminton/client/controller/CourtController.java) | `/client/v1/court` | 球馆列表、详情、场地可用性查询 |
| [`CerateOderController`](badminton-client/src/main/java/com/badminton/client/controller/CerateOderController.java) | `/client/v1/order` | 订单创建、列表查询、详情查询 |
| [`NotificationController`](badminton-client/src/main/java/com/badminton/client/controller/NotificationController.java) | `/client/v1/notification` | 消息列表、未读数量、标记已读、删除 |
| [`UserGameController`](badminton-client/src/main/java/com/badminton/client/controller/UserGameController.java) | `/client/v1/my/game` | 我发布的约球、我加入的约球 |
| [`FileUploadController`](badminton-client/src/main/java/com/badminton/client/controller/FileUploadController.java) | `/client/v1/file` | 单文件上传、多文件上传 |
| [`UserOnlineController`](badminton-client/src/main/java/com/badminton/client/controller/UserOnlineController.java) | `/client/v1/user/online` | 查询用户在线状态 |
| [`GameCommentController`](badminton-client/src/main/java/com/badminton/client/controller/GameCommentController.java) | `/client/v1/game/comment` | 评论发布、列表查询、点赞 |

**统一响应格式**：`Result<T>`
**统一接口前缀**：`/client/v1/`

---

#### 3️⃣ **badminton-common** - 公共能力模块

##### badminton-common-core
**职责**：核心工具类、统一响应、异常处理
**内容**：
- [`Result<T>`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/result/Result.java) - 统一响应格式封装
- [`GlobalExceptionHandler`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/exception/GlobalExceptionHandler.java) - 全局异常处理器
- [`BusinessException`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/exception/BusinessException.java) - 业务异常类
- [`HttpStatus`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/constant/HttpStatus.java) - HTTP 状态码枚举（含自定义业务码）
- DTO/VO 基类、分页结果封装

##### badminton-common-database
**职责**：数据库实体、Mapper 接口
**内容**：
- 实体类：`User`, `Court`, `CourtBooking`, `CourtBookingLock`, `CourtCourt`, `BaseEntity`
- Mapper 接口（MyBatis XML 映射）

##### badminton-common-security
**职责**：安全认证相关
**内容**：
- [`JwtUtil`](badminton-common/badminton-common-security/src/main/java/com/badminton/common/security/util/JwtUtil.java) - JWT 工具类（生成/解析 Token）
- [`UserQueryUtil`](badminton-common/badminton-common-security/src/main/java/com/badminton/common/security/util/UserQueryUtil.java) - 用户查询工具类（Token 解析、用户获取）
- 拦截器配置

##### badminton-common-redis
**职责**：Redis 配置（当前未实际使用）
**内容**：`RedisConfig` 配置类

##### badminton-common-rabbitmq
**职责**：RabbitMQ 配置（当前未实际使用）
**内容**：`RabbitMQConfig` 配置类

##### badminton-common-minio
**职责**：MinIO 文件存储服务
**内容**：
- `MinioService` - 文件上传、下载、删除服务
- `MinioUrlUtil` - 文件访问 URL 生成工具
- 存储策略：按日期分目录 `/badminton-files/yyyy/MM/dd/uuid_timestamp.ext`

---

#### 4️⃣ **业务服务模块**

##### badminton-service-user - 用户服务
**职责**：用户管理、认证、在线状态
**核心功能**：
- ✅ 用户登录（手机号 + 密码，BCrypt 验证）
- ✅ 用户注册
- ✅ 个人信息管理（昵称、头像、城市、学校、羽毛球等级）
- ✅ 密码修改
- ✅ 我的预约列表查询
- ✅ WebSocket 在线状态管理
  - 心跳机制（heartbeat → heartbeat_ack）
  - 在线/离线状态实时更新
  - 最后心跳时间追踪

**关键类**：
- [`UserAuthService`](badminton-service-user/src/main/java/com/badminton/service/user/service/UserAuthService.java) - 用户认证服务
- [`UserProfileService`](badminton-service-user/src/main/java/com/badminton/service/user/service/UserProfileService.java) - 用户资料服务
- [`UserOnlineService`](badminton-service-user/src/main/java/com/badminton/service/user/service/UserOnlineService.java) - 在线状态服务
- [`WebSocketServer`](badminton-service-user/src/main/java/com/badminton/service/user/WebSocket/WebSocketServer.java) - WebSocket 服务端

---

##### badminton-service-game - 约球服务
**职责**：约球活动管理
**核心功能**：
- ✅ 发布约球（标题、内容、时间、地点、人数限制、等级要求）
- ✅ 约球列表查询（支持城市、日期、等级筛选）
- ✅ 约球详情查看
- ✅ 加入约球（自动检查等级、人数、日期）
- ✅ 取消约球（仅发布者可操作，通知所有参与者）
- ✅ 退出约球（通知发布者）
- ✅ 我发布的/我加入的约球查询

**业务规则**：
- 等级匹配：用户等级需在 [minLevel, maxLevel] 范围内
- 人数控制：currentParticipants < maxParticipants 才能加入
- 时间校验：过期约球不可加入
- 幂等性：防止重复加入

**关键类**：
- [`GameService`](badminton-service-game/src/main/java/com/badminton/service/game/service/impl/GameServiceimpl.java) - 约球核心服务
- [`UserGameQueryService`](badminton-service-game/src/main/java/com/badminton/service/game/service/impl/UserGameQueryServiceImpl.java) - 约球查询服务

---

##### badminton-service-court - 场馆服务
**职责**：球馆与场地管理
**核心功能**：
- ✅ 球馆列表查询（支持城市、区域筛选）
- ✅ 球馆详情查看（价格、营业时间、图片）
- ✅ 场地可用性查询（按日期查看时间段状态）

**数据结构**：
```java
CourtVO {
  id, name, coverImage, address,
  pricePerHour, city, district, cityCode,
  status, businessHours, imagesList, description
}

TimeSlotVO {
  startTime, endTime,
  status (0:空闲 1:已预订 2:维修中 3:不可用)
}
```

**关键类**：
- [`CourtService`](badminton-service-court/src/main/java/com/badminton/service/court/service/CourtService.java) - 场馆服务

---

##### badminton-service-order - 订单服务
**职责**：订单管理与锁单机制
**核心功能**：
- ✅ 创建订单（锁单机制）
- ✅ 订单列表查询（按状态筛选）
- ✅ 订单详情查询

**核心流程**：
1. **锁单**：创建 `CourtBookingLock` 记录（状态 0=待支付，30 分钟过期）
2. **冲突检测**：检查时间段是否已被锁定或预订
3. **价格计算**：根据时长和单价自动计算总价
4. **双表设计**：
   - `court_booking_locks`：待支付订单
   - `orders`：已支付/已完成订单

**状态码**：
- 0: 待支付
- 1: 已支付
- 2: 已取消
- 3: 已退款
- 4: 已完成

**关键类**：
- [`OrderCreateService`](badminton-service-order/src/main/java/com/badminton/service/order/service/impl/OrderCreateServiceImpl.java) - 订单创建服务
- [`OrderQueryService`](badminton-service-order/src/main/java/com/badminton/service/order/service/impl/OrderQueryServiceImpl.java) - 订单查询服务

---

##### badminton-service-notification - 通知服务
**职责**：消息推送与管理
**核心功能**：
- ✅ 消息推送（系统通知、约球通知、互动通知）
- ✅ 消息列表查询（分页、按类型/已读状态筛选）
- ✅ 未读消息数量统计
- ✅ 消息已读标记
- ✅ 消息删除

**推送策略**：
```java
// 1. 写入消息表（持久化）
messageMapper.insert(message);

// 2. 查询用户在线状态
UserOnlineStatusDTO status = userOnlineService.getOnlineStatus(userId);

// 3. 在线则 WebSocket 推送，离线则跳过（消息已存库）
if (status.getOnlineStatus() == 1) {
    WebSocketServer.sendMessageToUser(userId, content);
}
```

**应用场景**：
- 用户加入约球 → 通知发布者
- 用户退出约球 → 通知发布者
- 取消约球 → 通知所有参与者

**关键类**：
- [`GameNotificationService`](badminton-service-notification/src/main/java/com/badminton/service/notification/service/impl/GameNotificationServiceImpl.java) - 通知服务

---

### 模块间调用关系

```
用户请求 → Controller → Service → Mapper → Database
                    ↓
              调用其他 Service
                    ↓
    ┌───────────────┼───────────────┐
    │               │               │
service-user   service-game   service-notification
    │               │               │
    └───────────────┴───────────────┘
                    ↓
            common-* (共享工具)
```

**典型业务流程示例**：

**用户加入约球**：
1. `GameController.join()` 接收请求
2. `GameService.join()` 处理业务逻辑
3. 调用 `UserQueryUtil.getUserByToken()` 获取用户信息
4. 调用 `gameMapper.join()` 更新参与人数
5. 调用 `GameNotificationService.pushNotification()` 通知发布者
6. `WebSocketServer.sendMessageToUser()` 实时推送消息

---

## 🚀 快速开始

### 1. 环境准备

**必需环境**：
- JDK 17（项目使用 Java 17）
- Maven 3.6+
- MySQL 8.0+

**可选环境**（根据需求）：
- Redis 6.0+（预留，当前未使用）
- RabbitMQ 3.8+（预留，当前未使用）
- MinIO（文件上传功能需要）

### 2. 数据库初始化

执行 `表结构.md` 中的 SQL 语句创建数据库和表。

**核心数据表**：
- `users` - 用户表
- `game_invites` - 约球表
- `game_participants` - 参与者表
- `courts` - 球馆表
- `court_courts` - 场地表
- `court_bookings` - 预约表
- `court_booking_locks` - 锁单表
- `orders` - 订单表
- `messages` - 消息表
- `user_online_status` - 在线状态表

### 3. 配置修改

#### 方式一：直接修改配置文件（推荐新手）

1. **复制配置文件模板**（如已存在可跳过）：
```bash
cp badminton-api/src/main/resources/application-client.example.yml \
   badminton-api/src/main/resources/application-client.yml
```

2. **编辑 `application-client.yml`**，修改以下关键配置：

```yaml
# ==================== 数据库配置（必填） ====================
spring:
  datasource:
    username: root                          # 你的数据库用户名
    password: your_database_password        # 【必填】你的数据库密码

# ==================== MinIO 配置（文件上传需要） ====================
minio:
  accessKey: your_minio_access_key          # 【必填】MinIO 访问密钥
  secretKey: your_minio_secret_key          # 【必填】MinIO 秘密密钥
  publicEndpoint: http://your-ip:9000       # 【必填】外部访问地址

# ==================== JWT 认证配置（必填） ====================
jwt:
  secret: your-random-secret-key-here       # 【必填】JWT 密钥，建议随机字符串
```

#### 方式二：使用环境变量（推荐）

```bash
# Linux/Mac
export DB_PASSWORD=your_password
export MINIO_ACCESS_KEY=your_key
export MINIO_SECRET_KEY=your_secret
export JWT_SECRET=your_random_secret
mvn spring-boot:run -Dspring-boot.run.profiles=client

# Windows PowerShell
$env:DB_PASSWORD="your_password"
$env:MINIO_ACCESS_KEY="your_key"
$env:MINIO_SECRET_KEY="your_secret"
$env:JWT_SECRET="your_random_secret"
mvn spring-boot:run -Dspring-boot.run.profiles=client
```

#### 配置项说明

| 配置项 | 环境变量 | 默认值 | 说明 |
|--------|---------|--------|------|
| 数据库用户名 | `DB_USERNAME` | `root` | MySQL 用户名 |
| 数据库密码 | `DB_PASSWORD` | 无 | **【必填】** MySQL 密码 |
| Redis 主机 | `REDIS_HOST` | `localhost` | Redis 地址（当前未使用） |
| Redis 密码 | `REDIS_PASSWORD` | 空 | Redis 密码（可选） |
| MinIO AccessKey | `MINIO_ACCESS_KEY` | 无 | **【必填】** MinIO 密钥 |
| MinIO SecretKey | `MINIO_SECRET_KEY` | 无 | **【必填】** MinIO 密钥 |
| MinIO 公共地址 | `MINIO_PUBLIC_ENDPOINT` | `http://your-public-ip:9000` | 文件访问 URL |
| JWT 密钥 | `JWT_SECRET` | `change-this-to-random-string-in-production` | **【必填】** Token 签名密钥 |

#### JWT 密钥生成方法

**重要**：生产环境必须使用随机字符串！

- **方法 1（在线）**：访问 https://randomkeygen.com/ 生成
- **方法 2（命令行）**：`openssl rand -base64 32`
- **方法 3（Python）**：`python -c "import secrets; print(secrets.token_urlsafe(32))"`
- **方法 4（手动）**：随意输入一串至少 32 位的随机字符

#### 注意事项

1. ⚠️ **首次运行前必须先修改配置**，否则项目无法启动
2. 🔒 **开源版本已移除真实密码**，请根据自己的环境配置
3. 📝 详细配置示例参考 [`application-client.example.yml`](badminton-api/src/main/resources/application-client.example.yml)
4. 🛡️ 不要将包含真实密码的配置文件提交到 Git

### 4. 启动项目

#### 管理端启动

```bash
# 切换到api模块
cd badminton-api

# 修改application.yml中的spring.profiles.active为admin

# 启动管理端
mvn spring-boot:run -Dspring-boot.run.profiles=admin
```

#### C端启动

```bash
# 切换到api模块
cd badminton-api

# 修改application.yml中的spring.profiles.active为client

# 启动C端
mvn spring-boot:run -Dspring-boot.run.profiles=client
```

### 5. 访问 API 文档

启动后访问：
- **C 端 API 文档**：http://localhost:8080/doc.html
- **管理端 API 文档**：http://localhost:8081/doc.html（管理端功能预留）

**API 测试工具**：推荐使用 Postman 或 Apifox

## ✨ 项目特点

### 1. 严格分层架构

```
Controller 层 → Service 层 → Mapper 层 → DO 层
    ↓             ↓           ↓          ↓
  接收请求     业务逻辑    数据库操作   数据库实体
  (DTO)       (处理)      (SQL)      
    ↓                                     
  返回结果                                 
  (VO)                                      
```

**数据流转**：
- 入参：DTO（数据传输对象）
- 出参：VO（视图对象）
- 数据库映射：DO（数据库实体）
- **禁止直接用实体接收/返回参数**

### 2. 统一规范

- ✅ **统一响应格式**：[`Result<T>`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/result/Result.java)
- ✅ **统一异常处理**：[`GlobalExceptionHandler`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/exception/GlobalExceptionHandler.java)
- ✅ **统一认证方式**：JWT Token（Header 中传递 `Authorization: Bearer xxx`）
- ✅ **统一接口前缀**：`/client/v1/`
- ✅ **统一文件上传**：MinioService + MinioUrlUtil
- ✅ **统一业务异常码**：[`HttpStatus`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/constant/HttpStatus.java) 枚举

### 3. 实时通信能力

**WebSocket 实现**：
- ✅ 心跳保活机制（heartbeat / heartbeat_ack）
- ✅ Token 认证建立连接
- ✅ 在线状态数据库同步
- ✅ 并发安全的 Session 管理（ConcurrentHashMap + synchronized）
- ✅ 断线重连处理

**端点路径**：`ws://localhost:8080/websocket?token=xxx`

### 4. 高并发处理设计

- ✅ **锁单机制**：防止超卖（唯一索引 + 事务）
- ✅ **乐观锁**：ON DUPLICATE KEY UPDATE
- ✅ **幂等性设计**：防止重复提交
- ✅ **分布式锁预留**：Redis 集成

### 5. 企业级特性

- ✅ 模块化设计，便于未来微服务拆分
- ✅ 全局异常处理
- ✅ JWT 认证 + BCrypt 密码加密
- ✅ MinIO 分布式文件存储
- ✅ 离线消息持久化
- ✅ 详细的日志记录

---

## 📋 已实现功能清单

### ✅ 用户模块
- [x] 用户登录（手机号 + 密码）
- [x] 用户注册
- [x] 获取用户信息
- [x] 修改用户信息
- [x] 修改密码
- [x] 我的预约列表查询
- [x] WebSocket 在线状态管理
- [x] 用户在线状态查询

### ✅ 约球模块
- [x] 获取约球列表（支持筛选）
- [x] 约球详情查询
- [x] 发布约球
- [x] 加入约球
- [x] 取消约球（发布者）
- [x] 退出约球（参与者）
- [x] 我发布的约球查询
- [x] 我加入的约球查询

### ✅ 场馆模块
- [x] 获取球馆列表
- [x] 球馆详情查询
- [x] 场地可用性查询

### ✅ 订单模块
- [x] 创建订单（锁单）
- [x] 订单列表查询
- [x] 订单详情查询

### ✅ 通知模块
- [x] 消息列表查询
- [x] 未读消息数量统计
- [x] 标记消息为已读
- [x] 删除消息
- [x] WebSocket 实时推送

### ✅ 文件上传模块
- [x] 单文件上传
- [x] 多文件上传
- [x] MinIO 存储
- [x] URL 自动生成

### ⏳ 评论模块
- [x] 发布评论
- [x] 评论列表查询
- [ ] 回复评论（预留）
- [ ] 评论点赞（预留）

### ❌ 未实现功能
- [ ] 验证码发送（需接入第三方服务）
- [ ] 在线支付（需接入支付宝/微信）
- [ ] 订单支付流程
- [ ] 订单取消定时任务
- [ ] 管理端完整功能
- [ ] 单元测试
- [ ] 性能优化（Redis 缓存）
- [ ] 消息队列异步处理（RabbitMQ）

---

## 📄 其他文档

- **接口文档**：`约球搭子平台 - 接口文档.md`
- **表结构设计**：`表结构.md`
- **模块化设计**：`约球搭子平台 - 模块化设计方案.md`

---

## 💡 开发建议

### 1. 代码规范

- **包名**：全小写，用点分隔（如 `com.badminton.client.controller`）
- **类名**：大驼峰命名（如 `UserController`）
- **方法名/变量名**：小驼峰命名（如 `getUserById`）
- **常量**：全大写，下划线分隔（如 `SUCCESS_CODE`）
- **数据库字段**：下划线分隔（自动转换为驼峰）

### 2. 开发流程

1. **新增功能**：先在对应的 Service 模块添加接口和实现
2. **Controller 调用**：在 Client 模块添加 Controller 接口
3. **测试验证**：通过 API 文档或 Postman 测试
4. **Git 提交**：使用语义化的 Commit 信息

### 3. 调试技巧

- 日志级别设置为 `debug` 查看详细 SQL
- 使用 Knife4j 直接测试接口
- WebSocket 连接问题查看浏览器 Console 和网络面板

---

## ⚠️ 注意事项

### 配置相关

1. ✅ **本项目可直接导入 IDEA 开发**
2. 🔒 **开源版本已移除所有敏感信息**，使用环境变量占位符
3. ⚠️ **首次运行前必须修改配置文件**：
   - 数据库密码（`DB_PASSWORD`）
   - MinIO 密钥（`MINIO_ACCESS_KEY`、`MINIO_SECRET_KEY`）
   - JWT 密钥（`JWT_SECRET`，建议使用随机字符串）
4. 📝 **配置方法**：
   - 方式一：直接修改 `application-client.yml`（推荐新手）
   - 方式二：使用环境变量（推荐生产环境）
5. 📋 **详细配置示例**参考 [`application-client.example.yml`](badminton-api/src/main/resources/application-client.example.yml)
6. 🛡️ **不要提交敏感信息**：`.gitignore` 已配置忽略 `*.local.yml` 文件

### 开发相关

7. ⏳ **部分业务逻辑已完善**，标注为 TODO 的项需要根据实际需求继续开发
8. ❌ **验证码、支付等功能需要接入第三方服务**（当前未实现）
9. 💡 **建议使用若依代码生成器生成基础 CRUD 代码**（可选）
10. 🔧 **启动前请确保 MySQL 已启动并正确配置**
11. 📝 **首次运行需先执行 SQL 脚本初始化数据库**

### 部署相关

12. 🔐 **生产环境部署时**：
    - 必须修改 JWT 密钥为随机字符串（至少 32 位）
    - 数据库密码不要使用弱密码
    - MinIO 密钥应妥善保管
    - 建议使用环境变量或配置中心管理敏感信息

---

## 🤝 参与贡献

欢迎提出 Issue 和 Pull Request！

### 贡献方向
- 🐛 Bug 修复
- 📝 文档完善
- ✨ 新功能开发
- 🚀 性能优化
- 💡 重构建议

---

## 📄 License

本项目采用 MIT 许可证。详见 [LICENSE](LICENSE) 文件。

---

## 👤 关于作者

本项目为个人学习实践项目，旨在展示 Spring Boot 全栈开发能力。

如有问题，欢迎通过 Issue 联系。

---

*文档版本：v2.0*  
*最后更新：2026-03-23*
