package com.badminton.service.user.service;

import com.badminton.service.user.domain.dto.UpdatePasswordDTO;
import com.badminton.service.user.domain.dto.UserUpdateDTO;
import com.badminton.service.user.domain.vo.UserProfileVO;

/**
 * 用户资料服务接口
 * 负责用户资料查询、修改等功能
 */
public interface UserProfileService {
    
    /**
     * 获取用户信息
     * @param token 用户 token
     * @return 用户信息
     */
    UserProfileVO getProfile(String token);
    
    /**
     * 修改用户信息
     * @param token 用户 token
     * @param userUpdateDTO 用户更新信息
     * @return 更新结果
     */
    Integer updateProfile(String token, UserUpdateDTO userUpdateDTO);


    /**
     * 修改用户密码
     * @param token 用户 token
     * @param updatePasswordDTO 更新密码
     * @return 更新结果
     */
    Integer updatePassword(String token, UpdatePasswordDTO updatePasswordDTO);
}
