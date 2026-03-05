# 约球搭子平台 - 后端项目

## 项目简介

约球搭子平台是一个羽毛球约球社交 + 场馆预约O2O平台的后端项目，采用SpringBoot + MyBatis-Plus + Maven分模块架构。

## 技术栈

- **基础框架**：SpringBoot 2.7.x + MyBatis-Plus 3.5.x + Maven 分模块
- **数据库**：MySQL 8.0
- **缓存**：Redis
- **消息队列**：RabbitMQ
- **认证**：JWT
- **API文档**：Knife4j
- **工具库**：Lombok、commons-lang3、FastJSON

## 模块架构

```
badminton-platform/
├── badminton-api/                    # 统一API接口层
├── badminton-admin/                  # 管理端模块
├── badminton-client/                 # C端模块
├── badminton-common/                 # 公共模块
│   ├── badminton-common-core/        # 核心公共模块
│   ├── badminton-common-database/    # 数据库公共模块
│   ├── badminton-common-redis/       # Redis公共模块
│   ├── badminton-common-rabbitmq/    # RabbitMQ公共模块
│   └── badminton-common-security/    # 安全公共模块
├── badminton-service-user/           # 用户服务
├── badminton-service-game/           # 约球服务
├── badminton-service-court/          # 场馆服务
├── badminton-service-order/          # 订单服务
└── badminton-service-notification/    # 通知服务
```

## 快速开始

### 1. 环境准备

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+
- RabbitMQ 3.8+

### 2. 数据库初始化

执行 `表结构.md` 中的SQL语句创建数据库和表。

### 3. 配置修改

修改 `badminton-api/src/main/resources/application-admin.yml` 和 `application-client.yml` 中的数据库、Redis、RabbitMQ配置。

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

### 5. 访问API文档

- 管理端API文档：http://localhost:8081/doc.html
- C端API文档：http://localhost:8080/doc.html

## 项目特点

### 1. 严格分层架构

- Controller层：接收请求参数（DTO），返回响应结果（VO）
- Service层：业务逻辑处理
- Mapper层：数据库操作
- DO层：数据库实体
- DTO层：数据传输对象（入参）
- VO层：视图对象（出参）

### 2. 统一规范

- 统一响应格式：Result<T>
- 统一异常处理：GlobalExceptionHandler
- 统一认证方式：JWT
- 统一接口前缀：/admin/v1/、/client/v1/、/service/v1/

### 3. 若依风格

- 代码命名规范
- 目录结构规范
- CRUD写法规范
- 兼容若依代码生成器使用

### 4. 企业级特性

- 面向未来演进，预留微服务拆分空间
- 统一响应格式封装
- 全局异常处理
- JWT认证
- Redis缓存
- RabbitMQ异步处理
- 分布式锁

## 接口文档

详细的接口文档请参考 `约球搭子平台-接口文档.md`

## 表结构设计

详细的表结构设计请参考 `表结构.md`

## 模块化设计

详细的模块化设计方案请参考 `约球搭子平台-模块化设计方案.md`

## 开发规范

### 1. 命名规范

- 包名：全小写，用点分隔
- 类名：大驼峰命名
- 方法名/变量名：小驼峰命名
- 常量：全大写，下划线分隔
- 数据库字段：下划线分隔（自动转换为驼峰）

### 2. 分层规范

- Controller → Service → Mapper → DO
- 入参用DTO、出参用VO、数据库映射用DO
- 禁止直接用实体接收/返回参数

### 3. 注释规范

- 类注释：使用类级别注释说明类的职责
- 方法注释：使用Swagger注解说明接口功能
- 字段注释：使用ApiModelProperty注解说明字段含义

## 注意事项

1. 本项目骨架已生成完整结构，可直接导入IDEA开发
2. 部分业务逻辑标注为TODO，需要根据实际需求完善
3. 验证码、支付等功能需要接入第三方服务
4. 建议使用若依代码生成器生成基础CRUD代码

## 联系方式

如有问题，请联系项目维护者。

---

*文档版本：v1.0*  
*更新时间：2026-02-26*
