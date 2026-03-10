package com.badminton.service.user.service.impl;

import com.badminton.common.core.domain.dto.UserOnlineStatusDTO;
import com.badminton.common.database.entity.User;
import com.badminton.common.database.mapper.UserMapper;
import com.badminton.service.user.service.UserOnlineService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserOnlineServiceimpl implements UserOnlineService {
    // 注入数据层Mapper
    @Autowired
    private UserMapper userMapper;
    /**
     * 核心方法：查询用户在线状态（供其他模块/Controller调用）
     */
    public UserOnlineStatusDTO getOnlineStatus(Long userId) {
        // 1. 调用Mapper查数据库
        User user = userMapper.selectOnlineStatusById(userId);
        if (user == null) {
            throw new RuntimeException("用户ID：" + userId + " 不存在");
        }

        // 2. 转换为公共DTO（避免暴露实体类，符合分层规范）
        UserOnlineStatusDTO dto = new UserOnlineStatusDTO();
        BeanUtils.copyProperties(user, dto);
        return dto;
    }

    /**
     * 更新用户在线状态（上线=1，下线=0）
     */
    public void updateOnlineStatus(Long userId, Integer status) {
        int updateCount = userMapper.updateOnlineStatus(userId, status);
        if (updateCount == 0) {
            throw new RuntimeException("更新用户" + userId + "在线状态失败");
        }
    }

    /**
     * 更新用户最后心跳时间
     */
    public void updateLastHeartbeatTime(Long userId) {
        int updateCount = userMapper.updateLastHeartbeatTime(userId);
        if (updateCount == 0) {
            throw new RuntimeException("更新用户" + userId + "心跳时间失败");
        }
    }
}
