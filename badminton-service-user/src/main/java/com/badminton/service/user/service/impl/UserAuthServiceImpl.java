package com.badminton.service.user.service.impl;

import com.badminton.common.core.exception.BusinessException;
import com.badminton.service.user.domain.dto.UserLoginDTO;
import com.badminton.service.user.domain.vo.LoginVO;
import com.badminton.service.user.entity.User;
import com.badminton.service.user.mapper.UserMapper;
import com.badminton.service.user.service.UserAuthService;
import com.badminton.service.user.util.PasswordUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.badminton.common.security.jwt.JwtUtil;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * 用户认证服务实现类
 * 负责用户登录、注册等认证相关功能
 */
@Service
public class UserAuthServiceImpl implements UserAuthService {

    private static final Logger log = LoggerFactory.getLogger(UserAuthServiceImpl.class);

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;  // 用于手动缓存

    /**
     * 用户登录
     */
    @Override
    public User login(UserLoginDTO loginDTO) {
        log.info("用户登录");
        
        // 1. 校验用户名提交的账户密码是否为空
        // 同时判断：null、空字符串、全空格
        if (loginDTO.getPhone() == null) {
            throw new IllegalArgumentException("手机号不能为空");
        }
        if (loginDTO.getPassword() == null || loginDTO.getPassword().length() == 0) {
            throw new BusinessException("密码不能为空");
        }
        
        // 2. 从数据库查询用户
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("phone", loginDTO.getPhone());
        User user = userMapper.selectOne(wrapper);
        
        // 3. 校验用户是否存在
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        
        // 4. 校验密码
        // 使用 BCrypt 验证密码
        if (!PasswordUtil.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new BusinessException("密码错误");
        }
        
        // 5. 登录成功后手动缓存 User 实体
        try {
            String cacheKey = "user:user:id:" + user.getId();
            redisTemplate.opsForValue().set(cacheKey, user, 30, TimeUnit.MINUTES);
            log.info("用户缓存成功，userId: {}", user.getId());
        } catch (Exception e) {
            log.error("用户缓存失败，但不影响登录，userId: {}", user.getId(), e);
        }
        
        // 6. 返回 User 实体
        log.info("用户登录成功");
        LoginVO loginVO = new LoginVO();
        // ✅ 生成包含公开用户信息的 Token（不包含手机号等敏感信息）
        String token = jwtUtil.generateTokenWithUserInfo(
            user.getUserKey(),
            user.getNickname(),
            user.getAvatarUrl(),
            user.getBadmintonLevel()
        );
        loginVO.setToken("Bearer " + token);
        BeanUtils.copyProperties(user, loginVO);
        return user;
    }

    /**
     * 用户注册
     */
    @Override
    public LoginVO register(UserLoginDTO registerDTO) {
        log.info("用户注册");
        
        // 1. 校验用户名提交的账户密码是否为空
        if (registerDTO.getPhone() == null) {
            throw new IllegalArgumentException("手机号不能为空");
        }
        if (registerDTO.getPassword() == null || registerDTO.getPassword().length() == 0) {
            throw new BusinessException("密码不能为空");
        }
        
        // 2. 校验用户名是否存在
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("phone", registerDTO.getPhone());
        User user = userMapper.selectOne(wrapper);
        
        if (user != null) {
            throw new BusinessException("用户已存在");
        }
        
        // 3. 创建用户
        user = new User();
        // 设置手机号
        user.setPhone(String.valueOf(registerDTO.getPhone()));
        // 设置密码
        user.setPassword(PasswordUtil.encode(registerDTO.getPassword()));
        // 设置用户名
        user.setNickname("用户" + registerDTO.getPhone());
        // 设置用户中羽等级
        user.setBadmintonLevel(0);
        // 设置用户状态
        user.setStatus(1);
        // 设置用户 Key uuid
        String userKeyWithoutDash = UUID.randomUUID().toString().replace("-", "");
        user.setUserKey(userKeyWithoutDash);
        // 设置创建 时间
        user.setCreatedAt(new java.util.Date());
        user.setUpdatedAt(new java.util.Date());
        // 插入用户（会自动填充 createdAt 和 updatedAt）
        int insert = userMapper.insert(user);
        
        // 4. 注册成功后手动缓存 User 实体
        try {
            String cacheKey = "user:user:id:" + user.getId();
            redisTemplate.opsForValue().set(cacheKey, user, 30, TimeUnit.MINUTES);
            log.info("新用户缓存成功，userId: {}", user.getId());
        } catch (Exception e) {
            log.error("新用户缓存失败，但不影响注册，userId: {}", user.getId(), e);
        }
        
        // 5. 返回登录信息
        log.info("用户注册成功，userId: {}", user.getId());
        LoginVO loginVO = new LoginVO();
        // ✅ 生成包含公开用户信息的 Token（⚠️ 不包含手机号等敏感信息）
        String token = jwtUtil.generateTokenWithUserInfo(
            user.getUserKey(),
            user.getNickname(),
            user.getAvatarUrl(),
            user.getBadmintonLevel()
        );
        loginVO.setToken("Bearer " + token);
        BeanUtils.copyProperties(user, loginVO);
        
        return loginVO;
    }
}
