package com.badminton.common.security.interceptor;

import com.badminton.common.core.constant.Constant;
import com.badminton.common.core.constant.HttpStatus;
import com.badminton.common.core.exception.BusinessException;
import com.badminton.common.security.context.UserContext;
import com.badminton.common.security.jwt.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 认证拦截器
 * 登录校验、权限校验
 */
@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;
    
    /**
     * 免登录接口白名单
     */
    private static final String[] WHITE_LIST = {
            // 登录注册相关
            "/client/v1/user/login",
            "/client/v1/user/register",
            "/client/v1/user/send-code",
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
        
        // 白名单直接放行
        for (String whiteUrl : WHITE_LIST) {
            log.debug("检查白名单: {} vs {}", requestURI, whiteUrl);
            if (requestURI.startsWith(whiteUrl)) {
                log.debug("白名单匹配成功，放行请求: {}", requestURI);
                return true;
            }
        }
        
        // 获取 token
        String token = request.getHeader(Constant.AUTHORIZATION);
        if (token == null || !token.startsWith(Constant.BEARER_PREFIX)) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "未登录或登录已过期");
        }
                
        // 去掉 Bearer 前缀
        token = token.substring(Constant.BEARER_PREFIX.length());
                
        // 解析 token 获取 userKey（不是 userId）
        String userKey = jwtUtil.getUserKeyFromToken(token);
        if (userKey == null) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "未登录或登录已过期");
        }
                
        log.debug("用户认证成功，userKey: {}, requestURI: {}", userKey, requestURI);
        
        return true;
    }
    
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 清除用户上下文
        UserContext.clear();
    }
    
}
