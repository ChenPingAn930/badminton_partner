package com.badminton.gateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

/**
 * 网关 JWT 工具类
 * 
 * 注意：由于网关是响应式环境（WebFlux），而公共模块的 JwtUtil 是 Servlet 环境，
 * 所以网关需要独立的 JWT 解析工具。
 */
@Slf4j
@Component
public class GatewayJwtUtil {
    /**
     * JWT 密钥（从配置文件读取，与微服务保持一致）
     */
    @Value("${jwt.secret:badminton-platform-secret-key-for-jwt-token-generation-and-validation-must-be-at-least-256-bits-long}")
    private String secret;
    /**
     * 获取签名密钥
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
    /**
     * 从 Token 中获取 userKey
     * 
     * @param token JWT Token（不含 Bearer 前缀）
     * @return userKey，解析失败返回 null
     */
    public String getUserKeyFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
            
            return claims.get("userKey", String.class);
        } catch (Exception e) {
            log.error("JWT 解析失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 从 Token 中获取用户 ID
     */
    public Long getUserIdFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
            
            return claims.get("userId", Long.class);
        } catch (Exception e) {
            log.debug("从 token 中获取用户 ID 失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 从 Token 中获取手机号
     */
    public String getPhoneFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
            
            return claims.get("phone", String.class);
        } catch (Exception e) {
            log.debug("从 token 中获取手机号失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 从 Token 中获取昵称
     */
    public String getNicknameFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
            
            return claims.get("nickname", String.class);
        } catch (Exception e) {
            log.debug("从 token 中获取昵称失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 从 Token 中获取头像 URL
     */
    public String getAvatarUrlFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
            
            return claims.get("avatarUrl", String.class);
        } catch (Exception e) {
            log.debug("从 token 中获取头像 URL 失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 从 Token 中获取羽毛球等级
     */
    public Integer getBadmintonLevelFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
            
            return claims.get("badmintonLevel", Integer.class);
        } catch (Exception e) {
            log.debug("从 token 中获取羽毛球等级失败: {}", e.getMessage());
            return null;
        }
    }
}
