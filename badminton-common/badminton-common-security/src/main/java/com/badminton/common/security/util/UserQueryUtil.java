package com.badminton.common.security.util;

import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.feign.UserFeignClient;
import com.badminton.common.security.context.UserContext;
import com.badminton.common.security.jwt.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 用户查询工具类（生产环境优化版）
 * 
 * @author badminton-platform
 * 
 * 职责：
 * 1. 优先从 UserContext（ThreadLocal）获取用户信息（高性能）
 * 2. 如果 UserContext 为空，则通过 Feign 查询数据库（兜底方案）
 * 
 * ⚠️ 安全提示：
 * - JWT 是 Base64 编码而非加密，不要放入敏感信息（如手机号、密码等）
 * - 当前架构只将公开信息（昵称、头像、等级）放入 JWT
 * - 敏感信息（手机号、userId）需要通过 Feign 查询或从数据库获取
 * 
 * 注意：
 * - 在网关认证架构下，UserContext 应该始终有值
 * - Feign 查询仅作为兜底方案，防止特殊情况
 */
@Slf4j
@Component
public class UserQueryUtil {

    @Autowired(required = false)
    private JwtUtil jwtUtil;

    @Autowired(required = false)
    private UserFeignClient userFeignClient;

    /**
     * 根据 Token 获取用户 Key（兼容旧方法）
     *
     * @param token 用户令牌（包含或不包含 Bearer 前缀）
     * @return 用户 Key
     * @throws RuntimeException 如果 token 无效或用户未登录
     * @deprecated 建议使用 getCurrentUserKey() 直接从上下文获取
     */
    @Deprecated
    public String getUserKeyFromToken(String token) {
        if (StringUtils.isBlank(token)) {
            log.error("Token 为空");
            throw new RuntimeException("Token 不能为空");
        }
        
        if (jwtUtil == null) {
            log.error("JwtUtil 未注入，无法解析 Token");
            throw new RuntimeException("系统配置错误");
        }
        
        String userKey = jwtUtil.getUserKeyFromToken(token);
        if (StringUtils.isBlank(userKey)) {
            log.error("Token 无效，无法获取用户 Key");
            throw new RuntimeException("用户未登录或 Token 已过期");
        }
        
        return userKey;
    }

    /**
     * ✅ 推荐方法：获取当前用户 Key（从 ThreadLocal 直接获取，高性能）
     *
     * @return 用户 Key
     * @throws RuntimeException 如果用户未登录
     */
    public String getCurrentUserKey() {
        UserContext context = UserContext.get();
        if (context == null || StringUtils.isBlank(context.getUserKey())) {
            log.error("用户上下文为空，可能是未登录或拦截器未生效");
            throw new RuntimeException("用户未登录");
        }
        return context.getUserKey();
    }

    /**
     * ✅ 推荐方法：获取当前用户 DTO（从 ThreadLocal 直接获取，无需查库）
     *
     * @return 用户 DTO
     * @throws RuntimeException 如果用户未登录
     */
    public UserDTO getCurrentUser() {
        UserContext context = UserContext.get();
        if (context == null || StringUtils.isBlank(context.getUserKey())) {
            log.error("用户上下文为空，可能是未登录或拦截器未生效");
            throw new RuntimeException("用户未登录");
        }
        
        // ✅ 直接从上下文转换
        UserDTO userDTO = new UserDTO();
        userDTO.setUserKey(context.getUserKey());
        userDTO.setId(context.getUserId());
        userDTO.setPhone(context.getPhone());
        userDTO.setNickname(context.getNickname());
        userDTO.setAvatarUrl(context.getAvatarUrl());
        userDTO.setBadmintonLevel(context.getBadmintonLevel());
        
        // ⚠️ 如果 userId 为 null（网关未传递），则通过 Feign 查询完整用户信息
        if (userDTO.getId() == null && userFeignClient != null) {
            log.debug("UserContext 中 userId 为空，通过 Feign 查询完整用户信息，userKey: {}", context.getUserKey());
            UserDTO fullUser = userFeignClient.getUserByUserKey(context.getUserKey());
            if (fullUser != null) {
                // 更新 UserContext，避免下次重复查询
                context.setUserId(fullUser.getId());
                context.setPhone(fullUser.getPhone());
                context.setNickname(fullUser.getNickname());
                context.setAvatarUrl(fullUser.getAvatarUrl());
                context.setBadmintonLevel(fullUser.getBadmintonLevel());
                // 返回完整用户信息
                return fullUser;
            }
        }
        
        log.debug("从 UserContext 获取用户信息：userKey={}, userId={}", 
                  context.getUserKey(), context.getUserId());
        
        return userDTO;
    }

    /**
     * 根据 Token 获取用户 DTO（兼容旧方法，已优化）
     *
     * @param token 用户令牌（包含或不包含 Bearer 前缀）
     * @return 用户 DTO
     * @throws RuntimeException 如果 token 无效、用户未登录或用户不存在
     * @deprecated 建议使用 getCurrentUser() 直接从上下文获取
     */
    @Deprecated
    public UserDTO getUserByToken(String token) {
        // ✅ 优先从 UserContext 获取（高性能）
        try {
            return getCurrentUser();
        } catch (Exception e) {
            log.warn("从 UserContext 获取用户失败，尝试通过 Feign 查询: {}", e.getMessage());
        }
        
        // 兜底方案：通过 Feign 查询（低性能，但保证可用性）
        if (jwtUtil == null || userFeignClient == null) {
            log.error("JwtUtil 或 UserFeignClient 未注入");
            throw new RuntimeException("系统配置错误");
        }
        
        String userKey = getUserKeyFromToken(token);
        log.info("通过 Feign 查询用户，userKey: {}", userKey);
        
        UserDTO user = userFeignClient.getUserByUserKey(userKey);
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
