# 使用 Eclipse Temurin JDK 17 作为基础镜像（轻量级、开源）
FROM eclipse-temurin:17-jdk-alpine

# 设置工作目录
WORKDIR /app

# 安装时区数据（中国时区）
RUN apk add --no-cache tzdata && \
    cp /usr/share/zoneinfo/Asia/Shanghai /etc/localtime && \
    echo "Asia/Shanghai" > /etc/timezone

# 复制 Maven 构建好的 jar 包到容器中
COPY target/badminton-service-user-1.0.0.jar app.jar

# 暴露服务端口（用户服务默认 8086）
EXPOSE 8086

# 设置 JVM 参数（可根据服务器配置调整）
ENV JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"

# 启动应用
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar app.jar"]
