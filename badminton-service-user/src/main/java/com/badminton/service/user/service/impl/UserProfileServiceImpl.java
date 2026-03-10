package com.badminton.service.user.service.impl;

import com.badminton.common.core.exception.BusinessException;
import com.badminton.service.user.domain.dto.UpdatePasswordDTO;
import com.badminton.service.user.domain.dto.UserUpdateDTO;
import com.badminton.service.user.domain.vo.UserProfileVO;
import com.badminton.common.database.entity.User;
import com.badminton.common.database.mapper.UserMapper;
import com.badminton.service.user.service.UserProfileService;
import com.badminton.service.user.util.PasswordUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.badminton.common.security.jwt.JwtUtil;

/**
 * 用户资料服务实现类
 * 负责用户资料查询、修改等功能
 */
@Service
public class UserProfileServiceImpl implements UserProfileService {

    private static final Logger log = LoggerFactory.getLogger(UserProfileServiceImpl.class);

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 获取用户信息
     */
    @Override
    public UserProfileVO getProfile(String token) {
        log.info("获取用户信息");
        
        // 解析 token 获取 userKey（JwtUtil 会自动去掉 Bearer 前缀）
        String userKey = jwtUtil.getUserKeyFromToken(token);
        
        if (StringUtils.isBlank(userKey)) {
            throw new BusinessException("未登录或登录已过期");
        }
        
        log.info("user_key: {}", userKey);
        
        // 根据 user_key 查询用户
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("user_key", userKey);
        User user = userMapper.selectOne(wrapper);
        
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        
        // 封装成 VO
        UserProfileVO userProfileVO = new UserProfileVO();
        BeanUtils.copyProperties(user, userProfileVO);
        
        return userProfileVO;
    }

    /**
     * 更新用户信息
     */
    @Override
    public Integer updateProfile(String token, UserUpdateDTO userUpdateDTO) {
        log.info("更新用户信息");
        
        String userKey = jwtUtil.getUserKeyFromToken(token);
        
        if (StringUtils.isBlank(userKey)) {
            throw new BusinessException("未登录或登录已过期");
        }
        
        // 根据 user_key 查询用户
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("user_key", userKey);
        User oldUser = userMapper.selectOne(wrapper);
        
        if (oldUser == null) {
            throw new BusinessException("用户不存在");
        }
        
        User user = new User();
        BeanUtils.copyProperties(oldUser, user);
        BeanUtils.copyProperties(userUpdateDTO, user);

        // 更新用户
        int update = userMapper.update(user, wrapper);
        log.info("用户信息更新成功");
        
        return update;
    }

    /**
     * 修改密码
     */
    public Integer updatePassword(String token, UpdatePasswordDTO updatePasswordDTO) {
        log.info("修改密码");
        //1.判断新旧密码是否一致
        if (updatePasswordDTO.getNewPassword().equals(updatePasswordDTO.getOldPassword())) {
            throw new BusinessException("新旧密码不能一致");
        }
        //2.根据user_key查询用户
        String userKey = jwtUtil.getUserKeyFromToken(token);
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("user_key", userKey);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        //3.判断旧密码是否正确
        if (!PasswordUtil.matches(updatePasswordDTO.getOldPassword(), user.getPassword())) {
            throw new BusinessException("旧密码错误");
        }
        //4.修改加密后的密码
        user.setPassword(PasswordUtil.encode(updatePasswordDTO.getNewPassword()));
        int update = userMapper.update(user, wrapper);
        return update;
    }
}
