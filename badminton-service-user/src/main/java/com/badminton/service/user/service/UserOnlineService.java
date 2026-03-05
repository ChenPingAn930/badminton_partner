package com.badminton.service.user.service;

import com.badminton.common.core.domain.dto.UserOnlineStatusDTO;

public interface UserOnlineService {
    /**
     * 查询用户在线状态
     * @param userId 用户ID
     * @return 用户在线状态 DTO
     */
    UserOnlineStatusDTO getOnlineStatus(Long userId);
    
    /**
     * 更新用户在线状态（上线=1，下线=0）
     * @param userId 用户ID
     * @param status 在线状态（0=离线，1=在线）
     */
    void updateOnlineStatus(Long userId, Integer status);
    
    /**
     * 更新用户最后心跳时间
     * @param userId 用户ID
     */
    void updateLastHeartbeatTime(Long userId);
}
