# 约球搭子平台 - 后端项目
## 📖 项目效果图
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2021.0.8-brightgreen.svg)](https://spring.io/projects/spring-cloud)

![屏幕截图 2026-03-23 164512.png](doc/屏幕截图%202026-03-23%20164512.png)
![屏幕截图 2026-03-23 164525.png](doc/屏幕截图%202026-03-23%20164525.png)
![屏幕截图 2026-03-23 164538.png](doc/屏幕截图%202026-03-23%20164538.png)
![屏幕截图 2026-03-23 164550.png](doc/屏幕截图%202026-03-23%20164550.png)
![屏幕截图 2026-03-23 164555.png](doc/屏幕截图%202026-03-23%20164555.png)
![屏幕截图 2026-03-23 164732.png](doc/屏幕截图%202026-03-23%20164732.png)
![屏幕截图 2026-03-23 164804.png](doc/屏幕截图%202026-03-23%20164804.png)

## 📖 项目简介

**约球搭子平台**是一个面向羽毛球爱好者的**约球社交 + 场馆预约 + AI智能服务**O2O 平台后端项目。项目采用 Spring Cloud 微服务架构，实现了用户管理、约球发布与加入、场馆查询与预订、订单管理、实时通知、AI智能客服等核心功能。

> **项目定位**：纯用户端（C 端）微服务后端系统，已完成核心业务逻辑开发

### ✨ 核心功能

- 👤 **用户系统**：注册登录、个人信息管理、在线状态追踪
- 🏸 **约球社交**：发布约球、加入约球、退出/取消约球、约球列表查询
- 🏟️ **场馆预约**：球馆查询、场地可用性查看、场地预订
- 📝 **订单管理**：创建订单、锁单机制、订单查询
- 🔔 **消息通知**：WebSocket 实时推送、离线消息存储、已读未读管理
- 🤖 **AI智能服务**：智能客服对话、文本润色、会话管理、历史记录查询

## 🛠️ 技术栈

### 核心技术
- **基础框架**：Spring Boot 3.4.3
- **微服务框架**：Spring Cloud 2024.0.0
- **微服务组件**：Spring Cloud Alibaba 2023.0.1.0
- **ORM 框架**：MyBatis-Plus 3.5.x（使用 XML 映射）
- **构建工具**：Maven 3.6+（多模块管理）
- **数据库**：MySQL 8.0
- **AI 框架**：Spring AI 1.0.0-M6（集成阿里云百炼平台）

### 微服务组件
- **服务注册发现**：Nacos Discovery
- **配置中心**：Nacos Config
- **API 网关**：Spring Cloud Gateway
- **服务调用**：OpenFeign
- **负载均衡**：Spring Cloud LoadBalancer

### 中间件
- **缓存**：Redis
- **消息队列**：RabbitMQ
- **对象存储**：MinIO
- **服务注册与配置**：Nacos 2.x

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

### 微服务架构图
```
                                    ┌─────────────────────┐
                                    │   客户端 (App/H5)    │
                                    └──────────┬──────────┘
                                               │
                                    ┌──────────▼──────────┐
                                    │  Nginx / SLB        │
                                    │  (负载均衡)          │
                                    └──────────┬──────────┘
                                               │
                        ┌──────────────────────▼──────────────────────┐
                        │     Spring Cloud Gateway (:8081)            │
                        │  - JWT 验证                                  │
                        │  - 用户信息注入 Header                       │
                        │  - 路由转发                                  │
                        │  - WebSocket 代理                            │
                        │  - 限流/熔断                                 │
                        └──────┬──────────┬──────────┬───────────────┘
                               │          │          │
                    ┌──────────▼───┐ ┌───▼────────┐ │
                    │  User        │ │  Court     │ │
                    │  Service     │ │  Service   │ │
                    │  :8086       │ │  :8082     │ │
                    │  user_db     │ │  court_db  │ │
                    └──────┬───────┘ └─────┬──────┘ │
                           │               │        │
                    ┌──────▼───────┐ ┌─────▼────────▼──┐
                    │  Order       │ │  Game           │
                    │  Service     │ │  Service        │
                    │  :8083       │ │  :8084          │
                    │  order_db    │ │  game_db        │
                    └──────┬───────┘ └─────┬───────────┘
                           │               │
                    ┌──────▼───────────────▼──────────┐
                    │  Notification  │                │
                    │  Service       │                │
                    │  :8085         │                │
                    │  notify_db     │                │
                    └────────────────┴────────────────┘
                    
        ┌─────────────────────────────────────────────────┐
        │              基础设施层                           │
        ├──────────────┬──────────────┬───────────────────┤
        │   Nacos      │   Redis      │   RabbitMQ        │
        │  (注册+配置)  │  (缓存+锁)   │  (异步消息)        │
        └──────────────┴──────────────┴───────────────────┘
        
        ┌─────────────────────────────────────────────────┐
        │              存储层                               │
        ├──────────────┬──────────────┬───────────────────┤
        │   MySQL      │   MinIO      │                   │
        │  (独立数据库)  │  (文件存储)   │                   │
        └──────────────┴──────────────┴───────────────────┘
```

### 服务依赖关系
```
Gateway
  ↓
User Service ←─────────────────────┐
  ↓                                │
Court Service                      │
  ↑                                │
  │ (Feign)                        │
Order Service ──→ Notification     │
  ↓                    ↑           │
Game Service ──────────┘           │
  ↓                                │
File Service (集成在User Service)   │
  (被所有服务调用)
```

### 各模块职责详解

#### 1️⃣ **badminton-gateway** - API 网关
**职责**：统一入口、JWT 验证、路由转发、用户信息注入
**内容**：
- `GatewayApplication` - 网关启动类
- `AuthGlobalFilter` - JWT 认证过滤器
- `application.yml` - 网关配置（端口 8081）
**端口**：8081

---

#### 2️⃣ **badminton-service-user** - 用户服务
**职责**：用户管理、认证、在线状态、文件上传
**已实现的 Controller**：

| Controller | 路径前缀 | 功能描述 |
|-----------|---------|---------|
| [`UserController`](badminton-service-user/src/main/java/com/badminton/service/user/controller/UserController.java) | `/client/v1/user` | 用户登录、注册、信息管理、密码修改、我的预约 |
| [`UserOnlineController`](badminton-service-user/src/main/java/com/badminton/service/user/controller/UserOnlineController.java) | `/client/v1/user/online` | 查询用户在线状态 |
| [`FileUploadController`](badminton-service-user/src/main/java/com/badminton/service/user/controller/FileUploadController.java) | `/client/v1/file` | 单文件上传、多文件上传 |

**端口**：8086
**数据库**：user_db

---

#### 3️⃣ **badminton-service-court** - 场馆服务
**职责**：球馆与场地管理
**已实现的 Controller**：

| Controller | 路径前缀 | 功能描述 |
|-----------|---------|---------|
| [`CourtController`](badminton-service-court/src/main/java/com/badminton/service/court/controller/CourtController.java) | `/client/v1/court` | 球馆列表、详情、场地可用性查询 |

**端口**：8082
**数据库**：court_db

---

#### 4️⃣ **badminton-service-order** - 订单服务
**职责**：订单管理与锁单机制
**已实现的 Controller**：

| Controller | 路径前缀 | 功能描述 |
|-----------|---------|---------|
| [`CreateOrderController`](badminton-service-order/src/main/java/com/badminton/service/order/controller/CreateOrderController.java) | `/client/v1/order` | 订单创建、列表查询、详情查询 |

**端口**：8083
**数据库**：order_db

---

#### 5️⃣ **badminton-service-game** - 约球服务
**职责**：约球活动管理
**已实现的 Controller**：

| Controller | 路径前缀 | 功能描述 |
|-----------|---------|---------|
| [`GameController`](badminton-service-game/src/main/java/com/badminton/service/game/controller/GameController.java) | `/client/v1/game/invite` | 约球列表、详情、发布、加入、取消、退出 |
| [`UserGameController`](badminton-service-game/src/main/java/com/badminton/service/game/controller/UserGameController.java) | `/client/v1/my/game` | 我发布的约球、我加入的约球 |
| [`GameCommentController`](badminton-service-game/src/main/java/com/badminton/service/game/controller/GameCommentController.java) | `/client/v1/game/comment` | 评论发布、列表查询、点赞 |

**端口**：8084
**数据库**：game_db

---

#### 6️⃣ **badminton-service-notification** - 通知服务
**职责**：消息推送与管理
**已实现的 Controller**：

| Controller | 路径前缀 | 功能描述 |
|-----------|---------|---------|
| [`NotificationController`](badminton-service-notification/src/main/java/com/badminton/service/notification/controller/NotificationController.java) | `/client/v1/notification` | 消息列表、未读数量、标记已读、删除 |

**端口**：8085
**数据库**：notification_db

---

#### 7️⃣ **badminton-service-PlatformAi** - AI智能服务
**职责**：AI对话、文本润色、会话管理、智能搜索
**已实现的 Controller**：

| Controller | 路径前缀 | 功能描述 |
|-----------|---------|---------|
| [`PlatformAiController`](badminton-service-PlatformAi/src/main/java/com/cpa/badmintonserviceplatformai/controller/PlatformAiController.java) | `/client/AI` | AI智能客服、文本润色、聊天列表、历史记录、AI搜索帖子 |

**端口**：8087
**数据库**：badminton-platformai
**AI模型**：阿里云百炼平台 qwen3.6-plus

**核心功能**：
- 🤖 **智能客服**：基于Spring AI的对话系统，支持多轮对话和上下文记忆
- ✍️ **文本润色**：帮助用户优化约球邀请文本
- 💬 **会话管理**：聊天会话列表、历史记录查询
- 🔒 **用户隔离**：ThreadLocal实现用户上下文传递，确保数据安全
- 🔍 **AI搜索**：自然语言搜索约球帖子，支持复杂语义查询（如"明天下午朝阳区适合新手的局"）
- 🛠️ **AI工具调用**：集成CourtTools和GameTools，AI可主动查询球馆、场地、约球信息
- 💾 **持久化存储**：DatabaseChatMemory实现聊天记录持久化到MySQL

**技术特点**：
- 使用 Spring AI OpenAI Starter 兼容阿里云百炼接口
- MessageChatMemoryAdvisor 实现会话级别的上下文管理
- Function Calling 机制让AI能够调用外部工具获取实时数据
- 自定义 DatabaseChatMemory 实现聊天记录的长期存储和检索

---

### 公共模块详解

#### badminton-common-core
**职责**：核心工具类、统一响应、异常处理、Feign客户端
**内容**：
- [`Result<T>`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/result/Result.java) - 统一响应格式封装
- [`GlobalExceptionHandler`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/exception/GlobalExceptionHandler.java) - 全局异常处理器
- [`BusinessException`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/exception/BusinessException.java) - 业务异常类
- [`HttpStatus`](badminton-common/badminton-common-core/src/main/java/com/badminton/common/core/constant/HttpStatus.java) - HTTP 状态码枚举（含自定义业务码）
- DTO/VO 基类、分页结果封装
- Feign 客户端接口（CourtFeignClient、GameNotificationFeignClient等）

#### badminton-common-database
**职责**：数据库基础配置（已简化，各服务独立管理自己的Entity和Mapper）
**内容**：
- `BaseEntity` - 基础实体类
- MyBatis Plus 配置

#### badminton-common-security
**职责**：安全认证相关
**内容**：
- [`JwtUtil`](badminton-common/badminton-common-security/src/main/java/com/badminton/common/security/util/JwtUtil.java) - JWT 工具类（生成/解析 Token）
- [`UserQueryUtil`](badminton-common/badminton-common-security/src/main/java/com/badminton/common/security/util/UserQueryUtil.java) - 用户查询工具类（从 Header 获取用户信息）

#### badminton-common-redis
**职责**：Redis 配置
**内容**：`RedisConfig` 配置类

#### badminton-common-rabbitmq
**职责**：RabbitMQ 配置
**内容**：`RabbitMQConfig` 配置类

#### badminton-common-minio
**职责**：MinIO 文件存储服务
**内容**：
- `MinioService` - 文件上传、下载、删除服务
- `MinioUrlUtil` - 文件访问 URL 生成工具
- 存储策略：按日期分目录 `/badminton-files/yyyy/MM/dd/uuid_timestamp.ext`

---

## 🤖 AI模块详细架构

### AI服务架构图
```
                                    ┌─────────────────────┐
                                    │   客户端请求         │
                                    └──────────┬──────────┘
                                               │
                                    ┌──────────▼──────────┐
                                    │  Gateway (JWT验证)   │
                                    │  注入 X-User-Key     │
                                    └──────────┬──────────┘
                                               │
                        ┌──────────────────────▼──────────────────────┐
                        │     PlatformAi Service (:8087)              │
                        │                                             │
                        │  ┌─────────────────────────────────────┐   │
                        │  │  PlatformAiController               │   │
                        │  │  - /polish (文本润色)               │   │
                        │  │  - /AIservice (智能客服)            │   │
                        │  │  - /chat-list (会话列表)            │   │
                        │  │  - /chat-history/{id} (历史记录)    │   │
                        │  │  - /search-posts (AI搜索帖子)       │   │
                        │  └──────────────┬──────────────────────┘   │
                        │                 │                          │
                        │  ┌──────────────▼──────────────────────┐   │
                        │  │  Spring AI ChatClient               │   │
                        │  │  - polishClient (润色专用)          │   │
                        │  │  - AIserviceClient (客服+工具)      │   │
                        │  │  - AIsearchClient (搜索专用)        │   │
                        │  └──────────────┬──────────────────────┘   │
                        │                 │                          │
                        │  ┌──────────────▼──────────────────────┐   │
                        │  │  DatabaseChatMemory                 │   │
                        │  │  (聊天记录持久化到MySQL)             │   │
                        │  └──────────────┬──────────────────────┘   │
                        │                 │                          │
                        │  ┌──────────────▼──────────────────────┐   │
                        │  │  AI Tools (Function Calling)        │   │
                        │  │  - CourtTools (球馆查询工具)        │   │
                        │  │  - GameTools (约球查询/发布工具)    │   │
                        │  └──────────────┬──────────────────────┘   │
                        └─────────────────┼──────────────────────────┘
                                          │
                    ┌─────────────────────┼─────────────────────┐
                    │                     │                     │
        ┌───────────▼──────────┐ ┌───────▼────────┐ ┌────────▼────────┐
        │  Court Service       │ │  Game Service  │ │  User Service   │
        │  (Feign调用)         │ │  (Feign调用)   │ │  (Feign调用)    │
        └──────────────────────┘ └────────────────┘ └─────────────────┘
                    
        ┌─────────────────────────────────────────────────┐
        │              基础设施层                           │
        ├──────────────┬──────────────┬───────────────────┤
        │   Nacos      │   MySQL      │   阿里云百炼       │
        │  (配置中心)   │  (聊天存储)   │  (qwen3.6-plus)   │
        └──────────────┴──────────────┴───────────────────┘
```

### AI核心技术实现

#### 1. Spring AI集成
- **框架版本**：Spring AI 1.0.0-M6
- **模型提供商**：阿里云百炼平台（OpenAI兼容接口）
- **使用模型**：qwen3.6-plus（通义千问）
- **接入方式**：spring-ai-openai-spring-boot-starter

#### 2. 会话管理
- **实现方式**：MessageChatMemoryAdvisor + DatabaseChatMemory
- **上下文传递**：ThreadLocal存储userId，确保用户数据隔离
- **持久化策略**：聊天记录存储到MySQL的chat_message表
- **会话标识**：通过chatid参数区分不同对话会话

#### 3. Function Calling（工具调用）
AI可以通过Function Calling机制主动调用以下工具：

**CourtTools（球馆工具）**：
- `searchCourts(name, cityName)` - 搜索球馆
- `searchCourtDetail(courtId)` - 查询球馆详情
- `searchCourtCourtDetail(courtCourtId)` - 查询场地详情

**GameTools（约球工具）**：
- `searchGames(cityCode, gameDate, minLevel, maxLevel)` - 查询约球列表
- `searchGameDetail(inviteId)` - 查询约球详情
- `publishGame(...)` - 发布约球

#### 4. 自然语言搜索
- **实现原理**：AI解析用户自然语言 → 提取查询条件 → 调用GameTools搜索
- **支持语义**：时间（明天下午）、地点（朝阳区）、等级（新手）、其他条件
- **缓存策略**：Redis缓存解析结果，过期时间30分钟

#### 5. 文本润色
- **独立客户端**：polishClient（不使用记忆功能）
- **系统提示词**：PolishSystem.Polish_SYSTEM（定义在常量类）
- **应用场景**：优化约球邀请文本，使其更吸引人

### AI服务配置要点

#### application.yml关键配置
```yaml
spring:
  ai:
    openai:
      api-key: ${DASHSCOPE_API_KEY}  # 阿里云百炼API密钥
      base-url: https://dashscope.aliyuncs.com/compatible-mode
      chat:
        options:
          model: qwen3.6-plus  # 使用的模型
          enable_search: false      # 关闭联网搜索
          enable_thinking: false    # 关闭深度思考
          incremental_output: true  # 启用增量输出
```

#### 环境变量要求
- `DASHSCOPE_API_KEY`：阿里云百炼平台API密钥
- `DB_PASSWORD`：数据库密码
- `NACOS_ADDR`：Nacos服务器地址

### AI模块依赖关系
```
PlatformAi Service
  ├── Spring AI (阿里云百炼)
  ├── MySQL (聊天记录存储)
  ├── Nacos (配置中心)
  ├── Redis (搜索缓存)
  ├── Court Service (Feign调用)
  ├── Game Service (Feign调用)
  └── User Service (Feign调用)
```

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
- Redis 6.0+（用于分布式锁 Redisson）
- RabbitMQ 3.8+（用于异步消息通知）
- MinIO（文件上传功能需要）
- Nacos 2.x（服务注册发现与配置中心）

### 2. 数据库初始化

项目采用微服务架构，每个服务有独立的数据库。需要创建以下数据库并执行对应的 SQL 脚本：

**数据库列表**：
- `badminton_user` - 用户服务数据库
- `badminton_court` - 场馆服务数据库
- `badminton_order` - 订单服务数据库
- `badminton_game` - 约球服务数据库
- `badminton_notification` - 通知服务数据库
- `badminton-platformai` - AI服务数据库

**各数据库核心表**：

**user_db**：
- `users` - 用户表
- `user_profiles` - 用户资料表
- `user_online_status` - 在线状态表

**court_db**：
- `courts` - 球馆表
- `court_courts` - 场地表
- `court_bookings` - 预约表

**order_db**：
- `orders` - 订单表
- `court_booking_locks` - 锁单表（待支付订单）
- `court_bookings` - 预约表（已支付订单）

**game_db**：
- `game_invites` - 约球表
- `game_participants` - 参与者表
- `game_comments` - 评论表

**notification_db**：
- `messages` - 消息表
- `notifications` - 通知表

**platformai_db**：
- `chat_message` - 聊天消息表（存储用户与AI的对话记录）

### 3. 配置修改

每个微服务都有独立的 `application.yml` 配置文件，当前配置指向远程服务器（192.168.191.128）。如需本地运行，需要修改以下配置：

**需要修改的配置项**：

1. **Nacos 地址**（所有服务）：
   - 当前：`192.168.191.128:8848`
   - 本地运行改为：`localhost:8848`

2. **数据库密码**（所有服务）：
   - 当前：`123456`
   - 改为你的 MySQL 密码

3. **RabbitMQ 配置**（game-service 和 notification-service）：
   - 当前 host：`192.168.191.128`
   - 本地运行改为：`localhost`
   - 当前 username：`hmall`，password：`123`
   - 根据实际 RabbitMQ 配置修改

4. **JWT 密钥**（gateway 和各服务）：
   - 必须保持一致
   - 当前值：`badminton-platform-secret-key-2026-for-jwt-token-generation-and-validation`

5. **AI API 密钥**（platform-ai-service）：
   - 配置环境变量 `DASHSCOPE_API_KEY`
   - 或使用 Nacos 配置中心管理

**注意**：生产环境请修改所有默认密码和密钥！

### 4. 启动项目

**启动顺序**：

1. **启动基础设施**：
   - Nacos Server（192.168.191.128:8848 或本地 localhost:8848）
   - MySQL（localhost:3306）
   - Redis（localhost:6379）
   - RabbitMQ（192.168.191.128:5672 或本地 localhost:5672）
   - MinIO（localhost:9000）

2. **启动微服务**（使用 IDEA 直接运行各服务的 Application 类）：
   - `GatewayApplication` (端口 8081)
   - `UserServiceApplication` (端口 8086)
   - `CourtServiceApplication` (端口 8082)
   - `OrderServiceApplication` (端口 8083)
   - `GameServiceApplication` (端口 8084)
   - `NotificationServiceApplication` (端口 8085)
   - `PlatformAiServiceApplication` (端口 8087)

**或者使用 Maven 命令启动**：
```bash
# 在各个服务模块目录下执行
mvn spring-boot:run
```

### 5. 访问 API 文档

所有服务启动后，通过网关访问：
- **API 文档**：http://localhost:8081/doc.html

**注意**：由于使用了 Gateway 路由，Swagger 文档可能需要配置聚合才能正常显示。建议使用 Postman 或 Apifox 进行接口测试。

**WebSocket 连接**：`ws://localhost:8081/websocket?token=xxx`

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
- ✅ AI 智能客服集成（Spring AI + 阿里云百炼）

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

### ✅ AI 智能服务模块
- [x] AI 智能客服对话（支持多轮对话）
- [x] 文本润色功能
- [x] 聊天会话列表查询
- [x] 聊天记录详情查询
- [x] 用户会话隔离
- [x] 对话历史持久化（MySQL）
- [x] AI 自然语言搜索帖子
- [x] AI 工具调用（查询球馆、场地、约球信息）
- [x] 会话级别上下文管理
- [ ] 流式输出（SSE）
- [ ] 自定义 AI 角色设定
- [ ] 向量数据库集成（用于更智能的语义搜索）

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
- **AI聊天服务接口文档**：`doc/AI聊天服务接口文档.md`
- **AI搜索帖子接口文档**：`doc/AI搜索帖子接口文档.md`
- **AI模块技术架构文档**：`doc/AI模块技术架构文档.md`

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
12. 🤖 **AI 服务需要配置阿里云百炼平台 API Key**（环境变量 `DASHSCOPE_API_KEY`）
13. 🛠️ **AI工具调用依赖**：确保 court-service 和 game-service 正常运行，AI才能调用相关工具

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

*文档版本：v2.2*  
*最后更新：2026-05-19*
