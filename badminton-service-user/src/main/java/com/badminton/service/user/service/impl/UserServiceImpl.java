package com.badminton.service.user.service.impl;

import com.badminton.service.user.entity.User;
import com.badminton.service.user.mapper.UserMapper;
import com.badminton.service.user.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

/**
 * 用户基础服务实现
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;

    // 根据用户 Key 获取用户
    @Override
    @Cacheable(cacheNames = "user", key = "'key:' + #userKey", unless = "#result == null")
    public User getUserByUserKey(String userKey) {
        if (userKey == null || userKey.isEmpty()) {
            return null;
        }
        
        log.debug("查询数据库：getUserByUserKey, userKey: {}", userKey);
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUserKey, userKey);
        return userMapper.selectOne(wrapper);
    }

    // 根据用户 ID 获取用户
    @Override
    @Cacheable(cacheNames = "user", key = "'id:' + #userId", unless = "#result == null")
    public User getUserById(Long userId) {
        if (userId == null) {
            return null;
        }
        
        return userMapper.selectById(userId);
    }
}
