package com.badminton.service.notification.service;

import com.badminton.common.core.result.PageResult;
import com.badminton.service.notification.domain.dto.NotificationQueryDTO;
import com.badminton.service.notification.domain.vo.NotificationVO;
import com.badminton.service.notification.domain.vo.UnreadCountVO;

/**
 * 通知服务接口
 */
public interface GameNotificationService {
    
    /**
     * 获取通知列表
     * @param token 用户令牌
     * @param queryDTO 查询条件
     * @return 通知列表分页结果
     */
    PageResult<NotificationVO> list(String token, NotificationQueryDTO queryDTO);
    
    /**
     * 推送通知（通用推送方法）
     * @param userId 接收消息的用户 ID
     * @param type 消息类型（1=系统通知 2=约球通知 3=互动通知）
     * @param title 消息标题
     * @param content 消息内容
     * @param relatedId 关联业务 ID（如约球 ID）
     * @param relatedType 关联业务类型（如 game_cancel）
     */
    void pushNotification(Long userId, Integer type, String title, String content, Long relatedId, String relatedType);
    
    /**
     * 获取未读消息数量
     * @param token 用户令牌
     * @return 未读消息数量
     */
    UnreadCountVO getUnreadCount(String token);
    
    /**
     * 标记消息为已读
     * @param token 用户令牌
     * @param messageId 消息ID
     */
    Integer markAsRead(String token, Long messageId);
    
    /**
     * 标记所有消息为已读
     *
     * @param token 用户令牌
     * @return
     */
    Integer markAllAsRead(String token);
    
    /**
     * 删除消息
     *
     * @param token     用户令牌
     * @param messageId 消息ID
     * @return
     */
    Integer deleteMessage(String token, Long messageId);
}
