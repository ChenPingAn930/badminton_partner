package com.badminton.common.security.jwt;

import com.badminton.common.core.constant.Constant;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT工具类
 * 生成/解析/验证token，匹配接口文档的认证方式
 */
@Slf4j
@Component
public class JwtUtil {
    

    /**
     * 用户ID
     */
    public static final String CLAIM_KEY_USER_ID = "userId";
    
    /**
     * 用户标识
     */
    private static final String CLAIM_KEY_USER_KEY = "userKey";
    
    /**
     * Token前缀
     */
    private static final String TOKEN_PREFIX = "Bearer ";
    
    /**
     * 主题
     */
    private static final String SUBJECT = "badminton-platform";
    
    /**
     * 密钥
     */
    @Value("${jwt.secret}")
    private String secret;
    
    /**
     * 获取签名密钥
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    
    /**
     * 过期时间（毫秒）
     */
    @Value("${jwt.expiration}")
    private Long expiration;
    
    /**
     * 生成token
     */
    public String generateToken(String userKey) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_KEY_USER_KEY, userKey);
        return generateToken(claims);
    }
    
    /**
     * 生成token
     */
    private String generateToken(Map<String, Object> claims) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);
        
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(SUBJECT)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    
//    /**
//     * 从token中获取用户ID
//     */
//    public Long getUserIdFromToken(String token) {
//        try {
//            Claims claims = getClaimsFromToken(token);
//            return Long.valueOf(claims.get(CLAIM_KEY_USER_ID).toString());
//        } catch (Exception e) {
//            log.error("从token中获取用户ID失败", e);
//            return null;
//        }
//    }

    /**
     * 从token中获取用户标识
     */
    public String getUserKeyFromToken(String token) {
        // 优化 1：先判空，避免后续解析 NPE（空指针异常）
        if (StringUtils.isBlank(token)) {
            log.warn("token 为空，无法获取用户标识");
            return null;
        }
            
        // 新增：去掉 Bearer 前缀（如果有的话）
        if (token.startsWith(Constant.BEARER_PREFIX)) {
            token = token.substring(Constant.BEARER_PREFIX.length());
        }
            
        try {
            Claims claims = getClaimsFromToken(token);
            // 优化 2：指定类型获取，避免 toString() 潜在的空指针
            return claims.get(CLAIM_KEY_USER_KEY, String.class);
        } catch (Exception e) {
            log.error("从 token 中获取用户标识失败，token:{}", token, e); // 优化 3：打印 token（脱敏可选），方便排查问题
            return null;
        }
    }
    
    /**
     * 从token中获取过期时间
     */
    private Date getExpirationDateFromToken(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            return claims.getExpiration();
        } catch (Exception e) {
            log.error("从token中获取过期时间失败", e);
            return null;
        }
    }
    
    /**
     * 从token中获取Claims
     */
    private Claims getClaimsFromToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            log.error("从token中获取Claims失败", e);
            return null;
        }
    }
    
    /**
     * 验证token是否过期
     */
    private Boolean isTokenExpired(String token) {
        try {
            Date expiration = getExpirationDateFromToken(token);
            return expiration.before(new Date());
        } catch (Exception e) {
            return true;
        }
    }
    
    /**
     * 验证token
     */
    public Boolean validateToken(String token, String userKey) {
        String tokenUserKey = getUserKeyFromToken(token);
        return (tokenUserKey.equals(userKey) && !isTokenExpired(token));
    }
    
    /**
     * 刷新token
     */
    public String refreshToken(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            claims.setIssuedAt(new Date());
            return generateToken(claims);
        } catch (Exception e) {
            log.error("刷新token失败", e);
            return null;
        }
    }
    
}
