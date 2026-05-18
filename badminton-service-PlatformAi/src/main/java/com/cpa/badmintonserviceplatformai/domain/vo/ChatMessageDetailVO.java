package com.cpa.badmintonserviceplatformai.domain.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 聊天消息详情VO
 */
@Data
public class ChatMessageDetailVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 消息ID
     */
    private Long id;
    
    /**
     * 角色：user（用户）或 assistant（AI助手）
     */
    private String role;
    
    /**
     * 消息内容
     */
    private String content;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
