package com.badminton.common.security.util;

import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.feign.UserFeignClient;
import com.badminton.common.security.jwt.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 用户查询工具类（过渡期使用）
 * 
 * @deprecated 此工具类将在引入 API Gateway 后被废弃。
 *             未来架构：Gateway 解析 JWT → 将用户信息放入 Header → 下游服务从 Header 获取
 *             当前用途：单体/微服务过渡期，直接从数据库查询用户信息
 * 
 * @author badminton-platform
 */
@Slf4j
@Component
public class UserQueryUtil {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserFeignClient userFeignClient;

    /**
     * 根据 Token 获取用户 Key
     *
     * @param token 用户令牌（包含或不包含 Bearer 前缀）
     * @return 用户 Key
     * @throws RuntimeException 如果 token 无效或用户未登录
     */
    public String getUserKeyFromToken(String token) {
        if (StringUtils.isBlank(token)) {
            log.error("Token 为空");
            throw new RuntimeException("Token 不能为空");
        }
        
        String userKey = jwtUtil.getUserKeyFromToken(token);
        if (StringUtils.isBlank(userKey)) {
            log.error("Token 无效，无法获取用户 Key");
            throw new RuntimeException("用户未登录或 Token 已过期");
        }
        
        return userKey;
    }

    /**
     * 根据 Token 获取用户 DTO
     *
     * @param token 用户令牌（包含或不包含 Bearer 前缀）
     * @return 用户 DTO
     * @throws RuntimeException 如果 token 无效、用户未登录或用户不存在
     */
    public UserDTO getUserByToken(String token) {
        // 1. 从 token 获取用户 Key
        String userKey = getUserKeyFromToken(token);
        log.info("获取用户 Key：{}", userKey);
        // 2. 根据 userKey 查询用户（通过 Feign 调用 user-service）
        UserDTO user = userFeignClient.getUserByUserKey(userKey);
        log.info("userFeignClient获取用户：{}", user);
        if (user == null) {
            log.error("用户不存在，userKey: {}", userKey);
            throw new RuntimeException("用户不存在");
        }
        return user;
    }

    /**
     * 根据 Token 获取用户 ID（仅获取 ID，性能更优）
     *
     * @param token 用户令牌（包含或不包含 Bearer 前缀）
     * @return 用户 ID
     * @throws RuntimeException 如果 token 无效、用户未登录或用户不存在
     */
    @Deprecated
    public Long getUserIdFromToken(String token) {
        UserDTO user = getUserByToken(token);
        return user.getId();
    }

    /**
     * 安全地从 Token 获取用户 Key（不抛异常，返回 null）
     *
     * @param token 用户令牌
     * @return 用户 Key，如果 token 无效则返回 null
     */
    public String getUserKeySafely(String token) {
        try {
            return getUserKeyFromToken(token);
        } catch (Exception e) {
            log.debug("获取用户 Key 失败：{}", e.getMessage());
            return null;
        }
    }

    /**
     * 安全地从 Token 获取用户（不抛异常，返回 null）
     *
     * @param token 用户令牌
     * @return 用户实体，如果 token 无效或用户不存在则返回 null
     */
    @Deprecated
    public UserDTO getUserSafely(String token) {
        try {
            return getUserByToken(token);
        } catch (Exception e) {
            log.debug("获取用户失败：{}", e.getMessage());
            return null;
        }
    }

    /**
     * 安全地从 Token 获取用户 ID（不抛异常，返回 null）
     *
     * @param token 用户令牌
     * @return 用户 ID，如果 token 无效或用户不存在则返回 null
     */
    @Deprecated
    public Long getUserIdSafely(String token) {
        try {
            return getUserIdFromToken(token);
        } catch (Exception e) {
            log.debug("获取用户 ID 失败：{}", e.getMessage());
            return null;
        }
    }
}
