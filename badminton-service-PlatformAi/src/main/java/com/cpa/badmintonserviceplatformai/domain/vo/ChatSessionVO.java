package com.cpa.badmintonserviceplatformai.domain.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 聊天会话列表项VO
 */
@Data
public class ChatSessionVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 会话ID
     */
    private String sessionId;
    
    /**
     * 最后一条消息内容
     */
    private String lastMessage;
    
    /**
     * 最后更新时间
     */
    private LocalDateTime updatedAt;
}