package com.badminton.gateway.filter;

import com.badminton.gateway.constant.GatewayAuthConstants;
import com.badminton.gateway.util.GatewayJwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

import static com.badminton.gateway.constant.GatewayAuthConstants.UserHeader.*;

/**
 * 网关全局认证过滤器
 * 
 * 职责：
 * 1. 验证 JWT Token（使用公共模块的 JwtUtil）
 * 2. 提取用户信息
 * 3. 将用户信息放入请求头，传递给下游微服务
 * 
 * @author badminton-platform
 */
@Slf4j
@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {
    // ==================== 白名单路径（无需认证）====================
    private static final List<String> WHITE_LIST = Arrays.asList(
        "/client/v1/user/login",           // 用户登录
        "/client/v1/user/register",        // 用户注册
        "/client/v1/user/send-code",       // 发送验证码
        "/internal/",                      // 内部服务调用
        "/doc.html",                       // Swagger 文档
        "/swagger-resources",              // Swagger 资源
        "/v2/api-docs",                    // API 文档
        "/webjars",                        // WebJars 资源
        "/favicon.ico",                    // 网站图标
        "/websocket"                       // WebSocket 连接（由下游服务自行验证 token）
    );

    @Autowired
    private GatewayJwtUtil gatewayJwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //获取请求路径
        String path = exchange.getRequest().getURI().getPath();
        log.debug("网关处理请求: {}", path);
        // 1. 白名单直接放行
        if (isWhiteList(path)) {
            log.debug("白名单路径，直接放行: {}", path);
            return chain.filter(exchange);
        }
        
        // 2. 获取 Token
        // 2.1 获取 Authorization 头
        String token = exchange.getRequest().getHeaders().getFirst(GatewayAuthConstants.AUTHORIZATION);
        if (token == null || !token.startsWith(GatewayAuthConstants.BEARER_PREFIX)) {
            log.warn("未携带有效 Token，路径: {}", path);
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
        
        // 3. 去掉 Bearer 前缀
        token = token.substring(GatewayAuthConstants.BEARER_PREFIX.length());
        
        // 4. ✅ 使用网关专用的 JwtUtil 解析 Token
        try {
            String userKey = gatewayJwtUtil.getUserKeyFromToken(token);
            
            if (userKey == null || userKey.isEmpty()) {
                log.warn("Token 解析失败或缺少 userKey，路径: {}", path);
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }
            
            // 5. ✅ 解析完整用户信息
            Long userId = gatewayJwtUtil.getUserIdFromToken(token);
            String phone = gatewayJwtUtil.getPhoneFromToken(token);
            String nickname = gatewayJwtUtil.getNicknameFromToken(token);
            String avatarUrl = gatewayJwtUtil.getAvatarUrlFromToken(token);
            Integer badmintonLevel = gatewayJwtUtil.getBadmintonLevelFromToken(token);
            
            // 6. ✅ 关键：将完整用户信息放入请求头，传递给下游微服务
            ServerHttpRequest.Builder requestBuilder = exchange.getRequest().mutate()
                .header(USER_KEY.getHeaderName(), userKey);
            
            // 添加可选字段（如果不为 null）
            if (userId != null) {
                requestBuilder.header(USER_ID.getHeaderName(), userId.toString());
            }
            if (phone != null) {
                requestBuilder.header(USER_PHONE.getHeaderName(), phone);
            }
            if (nickname != null) {
                requestBuilder.header(USER_NICKNAME.getHeaderName(), nickname);
            }
            if (avatarUrl != null) {
                requestBuilder.header(USER_AVATAR.getHeaderName(), avatarUrl);
            }
            if (badmintonLevel != null) {
                requestBuilder.header(USER_LEVEL.getHeaderName(), badmintonLevel.toString());
            }
            
            ServerHttpRequest mutatedRequest = requestBuilder.build();
            
            log.info("认证成功，userKey: {}, userId: {}, nickname: {}, 路径: {}", 
                    userKey, userId, nickname, path);
            
            // 8. 继续过滤链
            return chain.filter(exchange.mutate().request(mutatedRequest).build());
            
        } catch (Exception e) {
            log.error("Token 验证异常: {}", e.getMessage());
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }
    
    /**
     * 判断是否在白名单中
     * 
     * @param path 请求路径
     * @return true-在白名单中，false-不在白名单中
     */
    private boolean isWhiteList(String path) {
        return WHITE_LIST.stream().anyMatch(path::startsWith);
    }
    
    /**
     * 过滤器优先级（数值越小优先级越高）
     * -100 表示高优先级，在其他过滤器之前执行
     */
    @Override
    public int getOrder() {
        return -100;
    }
}
