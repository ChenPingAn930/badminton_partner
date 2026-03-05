package com.badminton.service.notification.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.service.notification.entity.Notification;
import org.apache.ibatis.annotations.Mapper;

/**
 * 通知Mapper
 */
@Mapper
public interface NotificationMapper extends BaseMapper<Notification> {
    
}
