package com.badminton.service.user.service;

import com.badminton.service.user.entity.User;
import org.springframework.cache.annotation.Cacheable;

/**
 * 用户基础服务接口
 */
public interface UserService {
    
    /**
     * 根据 userKey 查询用户
     * 
     * @param userKey 用户唯一标识
     * @return 用户实体，不存在返回 null
     */
    @Cacheable(cacheNames = "user", key = "'key:' + #userKey", unless = "#result == null")
    User getUserByUserKey(String userKey);
    
    /**
     * 根据 userId 查询用户（带缓存）
     * 
     * 缓存说明：
     * - cacheNames: 缓存名称空间
     * - key: 缓存的key，使用SpEL表达式
     * - unless: 条件表达式，结果为true时不缓存
     * 
     * @param userId 用户ID
     * @return 用户实体，不存在返回 null
     */
    @Cacheable(cacheNames = "user", key = "'id:' + #userId", unless = "#result == null")
    User getUserById(Long userId);
}
