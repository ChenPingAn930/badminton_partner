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
     * 昵称（公开信息，可放入 JWT）
     */
    private static final String CLAIM_KEY_NICKNAME = "nickname";
    
    /**
     * 头像URL（公开信息，可放入 JWT）
     */
    private static final String CLAIM_KEY_AVATAR = "avatarUrl";
    
    /**
     * 羽毛球等级（公开信息，可放入 JWT）
     */
    private static final String CLAIM_KEY_LEVEL = "badmintonLevel";
    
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
     * 生成token（仅包含 userKey）
     * @deprecated 建议使用 generateTokenWithUserInfo 以支持网关透传完整用户信息
     */
    @Deprecated
    public String generateToken(String userKey) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_KEY_USER_KEY, userKey);
        return generateToken(claims);
    }
    
    /**
     * 生成token（包含完整用户信息，推荐）
     * 
     * ⚠️ 安全提示：JWT 是 Base64 编码而非加密，不要放入敏感信息（如手机号、密码等）
     * 
     * @param userKey 用户唯一标识（UUID，无意义）
     * @param nickname 昵称（公开信息）
     * @param avatarUrl 头像URL（公开信息）
     * @param badmintonLevel 羽毛球等级（公开信息）
     * @return JWT Token
     */
    public String generateTokenWithUserInfo(String userKey, String nickname, 
                                            String avatarUrl, Integer badmintonLevel) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_KEY_USER_KEY, userKey);
        if (nickname != null) {
            claims.put(CLAIM_KEY_NICKNAME, nickname);
        }
        if (avatarUrl != null) {
            claims.put(CLAIM_KEY_AVATAR, avatarUrl);
        }
        if (badmintonLevel != null) {
            claims.put(CLAIM_KEY_LEVEL, badmintonLevel);
        }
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
     * 从 token 中获取昵称（公开信息）
     */
    public String getNicknameFromToken(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            return claims.get(CLAIM_KEY_NICKNAME, String.class);
        } catch (Exception e) {
            log.debug("从 token 中获取昵称失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 从 token 中获取头像 URL（公开信息）
     */
    public String getAvatarUrlFromToken(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            return claims.get(CLAIM_KEY_AVATAR, String.class);
        } catch (Exception e) {
            log.debug("从 token 中获取头像 URL 失败: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * 从 token 中获取羽毛球等级（公开信息）
     */
    public Integer getBadmintonLevelFromToken(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            return claims.get(CLAIM_KEY_LEVEL, Integer.class);
        } catch (Exception e) {
            log.debug("从 token 中获取羽毛球等级失败: {}", e.getMessage());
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
