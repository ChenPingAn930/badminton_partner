package com.badminton.gateway.constant;

/**
 * 网关认证相关常量
 */
public class GatewayAuthConstants {
    
    /**
     * Authorization 请求头名称
     */
    public static final String AUTHORIZATION = "Authorization";
    
    /**
     * Bearer 前缀
     */
    public static final String BEARER_PREFIX = "Bearer ";
    
    /**
     * 传递给微服务的用户信息请求头
     */
    public enum UserHeader {
        /**
         * 用户唯一标识
         */
        USER_KEY("X-User-Key"),
        
        /**
         * 用户 ID
         */
        USER_ID("X-User-Id"),
        
        /**
         * 手机号
         */
        USER_PHONE("X-User-Phone"),
        
        /**
         * 昵称
         */
        USER_NICKNAME("X-User-Nickname"),
        
        /**
         * 头像 URL
         */
        USER_AVATAR("X-User-Avatar"),
        
        /**
         * 羽毛球等级
         */
        USER_LEVEL("X-User-Level");
        
        private final String headerName;
        
        UserHeader(String headerName) {
            this.headerName = headerName;
        }
        
        public String getHeaderName() {
            return headerName;
        }
    }
}
