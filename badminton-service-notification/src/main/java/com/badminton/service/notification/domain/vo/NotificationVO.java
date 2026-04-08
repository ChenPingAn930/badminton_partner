package com.badminton.service.notification.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 消息列表 VO
 */
@Data
public class NotificationVO {
    
    /**
     * 消息 ID
     */
    private Long id;
    
    /**
     * 消息类型（1=系统通知 2=约球通知 3=互动通知）
     */
    private Integer type;
    
    /**
     * 消息标题
     */
    private String title;
    
    /**
     * 消息内容
     */
    private String content;
    
    /**
     * 关联业务 ID
     */
    private Long relatedId;
    
    /**
     * 关联业务类型（如 game_cancel, COMMENT）
     */
    private String relatedType;
    
    /**
     * 是否已读（0:未读 1:已读）
     */
    private Integer isRead;
    
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
