package com.cpa.badmintonserviceplatformai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 聊天消息实体类
 * 用于持久化用户与AI的对话记录
 */
@Data
@TableName("chat_message")
public class ChatMessage {
    
    /**
     * 主键ID（自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 会话ID（用于区分不同的对话会话）
     */
    private String sessionId;
    
    /**
     * 用户ID（可选，未登录用户为null）
     */
    private Long userId;
    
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
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
