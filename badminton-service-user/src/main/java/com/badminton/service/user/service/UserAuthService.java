package com.badminton.service.user.service;

import com.badminton.service.user.domain.dto.UserLoginDTO;
import com.badminton.service.user.domain.vo.LoginVO;
import com.badminton.service.user.entity.User;

/**
 * 用户认证服务接口
 * 负责用户登录、注册等认证相关功能
 */
public interface UserAuthService {
    
    /**
     * 用户登录
     *
     * @param loginDTO 登录信息
     * @return 登录凭证
     */
    User login(UserLoginDTO loginDTO);
    
    /**
     * 用户注册
     * @param registerDTO 注册信息
     * @return 登录凭证
     */
    LoginVO register(UserLoginDTO registerDTO);
}
