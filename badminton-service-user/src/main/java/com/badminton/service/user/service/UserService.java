package com.badminton.service.user.service;

import com.badminton.service.user.entity.User;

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
    User getUserByUserKey(String userKey);
    
    /**
     * 根据 userId 查询用户
     * 
     * @param userId 用户ID
     * @return 用户实体，不存在返回 null
     */
    User getUserById(Long userId);
}
