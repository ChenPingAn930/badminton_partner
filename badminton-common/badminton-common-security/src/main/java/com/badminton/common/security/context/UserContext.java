package com.badminton.common.security.context;

import com.alibaba.fastjson2.JSON;
import lombok.Data;

/**
 * 用户上下文
 * ThreadLocal存储当前登录用户信息，全局可获取
 */
@Data
public class UserContext {
    
    /**
     * 用户唯一标识（userKey）
     */
    private String userKey;
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 昵称
     */
    private String nickname;
    
    /**
     * 头像URL
     */
    private String avatarUrl;
    
    /**
     * 中羽等级
     */
    private Integer badmintonLevel;
    
    /**
     * 城市
     */
    private String city;
    
    /**
     * 区县
     */
    private String district;
    
    /**
     * 学校
     */
    private String school;
    
    /**
     * 用户上下文线程变量
     */
    private static final ThreadLocal<UserContext> USER_CONTEXT_THREAD_LOCAL = new ThreadLocal<>();
    
    /**
     * 设置当前用户上下文
     */
    public static void set(UserContext userContext) {
        USER_CONTEXT_THREAD_LOCAL.set(userContext);
    }
    
    /**
     * 获取当前用户上下文
     */
    public static UserContext get() {
        return USER_CONTEXT_THREAD_LOCAL.get();
    }
    
    /**
     * 获取当前用户ID
     */
    public static Long getCurrentUserId() {
        UserContext userContext = get();
        return userContext != null ? userContext.userId : null;
    }
    
    /**
     * 获取当前用户手机号
     */
    public static String getCurrentPhone() {
        UserContext userContext = get();
        return userContext != null ? userContext.phone : null;
    }
    
    /**
     * 清除当前用户上下文
     */
    public static void clear() {
        USER_CONTEXT_THREAD_LOCAL.remove();
    }
    
    // 手动添加setter方法以解决Lombok兼容性问题
    public void setUserKey(String userKey) {
        this.userKey = userKey;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    
    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
    
    public void setBadmintonLevel(Integer badmintonLevel) {
        this.badmintonLevel = badmintonLevel;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public void setDistrict(String district) {
        this.district = district;
    }
    
    public void setSchool(String school) {
        this.school = school;
    }
}
