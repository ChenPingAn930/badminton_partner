package com.badminton.common.security.interceptor;

import com.badminton.common.core.constant.HttpStatus;
import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.security.context.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 认证拦截器（生产环境优化版）
 * 
 * 职责：
 * 1. 从网关传递的请求头中获取用户信息
 * 2. 将用户信息放入 ThreadLocal，供业务层使用
 * 3. 请求结束后清理 ThreadLocal
 * 
 * 注意：
 * - 不再解析 JWT（由网关统一处理）
 * - 不再查询数据库（用户信息由网关传递）
 * - 仅作为安全兜底，防止绕过网关直接访问微服务
 */
@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    // ==================== 网关传递的用户信息请求头 ====================
    
    /**
     * 用户唯一标识
     */
    private static final String HEADER_USER_KEY = "X-User-Key";
    
    /**
     * 用户 ID
     */
    private static final String HEADER_USER_ID = "X-User-Id";
    
    /**
     * 手机号
     */
    private static final String HEADER_USER_PHONE = "X-User-Phone";
    
    /**
     * 昵称
     */
    private static final String HEADER_USER_NICKNAME = "X-User-Nickname";
    
    /**
     * 头像 URL
     */
    private static final String HEADER_USER_AVATAR = "X-User-Avatar";
    
    /**
     * 羽毛球等级
     */
    private static final String HEADER_USER_LEVEL = "X-User-Level";
    
    /**
     * 免登录接口白名单
     */
    private static final String[] WHITE_LIST = {
            // 登录注册相关
            "/client/v1/user/login",
            "/client/v1/user/register",
            "/client/v1/user/send-code",
            // 内部服务调用（不需要认证）
            "/internal/",
            // 接口文档
            "/doc.html",
            "/swagger-resources",
            "/v2/api-docs",
            "/webjars",
            "/favicon.ico"
    };
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();
        log.debug("拦截器处理请求: {}", requestURI);
        
        // 1. 白名单直接放行
        for (String whiteUrl : WHITE_LIST) {
            if (requestURI.startsWith(whiteUrl)) {
                log.debug("白名单匹配成功，放行请求: {}", requestURI);
                return true;
            }
        }
        
        // 2. ✅ 从请求头获取网关传递的用户信息（不再解析 JWT）
        String userKey = request.getHeader(HEADER_USER_KEY);
        String userIdStr = request.getHeader(HEADER_USER_ID);
        String phone = request.getHeader(HEADER_USER_PHONE);
        String nickname = request.getHeader(HEADER_USER_NICKNAME);
        String avatar = request.getHeader(HEADER_USER_AVATAR);
        String levelStr = request.getHeader(HEADER_USER_LEVEL);
        
        // 3. 验证用户信息是否存在（防止绕过网关直接访问）
        if (userKey == null || userKey.isEmpty()) {
            log.warn("请求头中缺少用户信息（可能是绕过网关直接访问），路径: {}", requestURI);
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "未登录或登录已过期");
        }
        
        // 4. ✅ 构建 UserContext（从 Header 直接获取，无需查数据库）
        UserContext userContext = new UserContext();
        userContext.setUserKey(userKey);
        
        // 解析用户 ID
        if (userIdStr != null && !userIdStr.isEmpty()) {
            try {
                userContext.setUserId(Long.parseLong(userIdStr));
            } catch (NumberFormatException e) {
                log.warn("用户 ID 格式错误: {}", userIdStr);
            }
        }
        
        // 设置其他可选字段
        userContext.setPhone(phone);
        userContext.setNickname(nickname);
        userContext.setAvatarUrl(avatar);
        if (levelStr != null && !levelStr.isEmpty()) {
            try {
                userContext.setBadmintonLevel(Integer.parseInt(levelStr));
            } catch (NumberFormatException e) {
                log.warn("羽毛球等级格式错误: {}", levelStr);
            }
        }
        
        // 5. 存入 ThreadLocal
        UserContext.set(userContext);
        
        log.debug("用户认证成功，userKey: {}, userId: {}, 路径: {}", 
                  userKey, userContext.getUserId(), requestURI);
        
        return true;
    }
    
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 清除用户上下文
        UserContext.clear();
    }
    
}
