package com.cpa.badmintonserviceplatformai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cpa.badmintonserviceplatformai.entity.ChatMessage;

import java.util.List;

/**
 * 聊天消息Service接口
 */
public interface ChatMessageService extends IService<ChatMessage> {
    
    /**
     * 保存用户消息
     * 
     * @param sessionId 会话ID
     * @param userId 用户ID（可为null）
     * @param content 消息内容
     */
    void saveUserMessage(String sessionId, Long userId, String content);
    
    /**
     * 保存AI回复消息
     * 
     * @param sessionId 会话ID
     * @param userId 用户ID（可为null）
     * @param content AI回复内容
     */
    void saveAssistantMessage(String sessionId, Long userId, String content);
    
    /**
     * 查询指定会话的历史消息
     * 
     * @param sessionId 会话ID
     * @return 历史消息列表（按时间升序）
     */
    List<ChatMessage> getHistoryMessages(String sessionId);
    
    /**
     * 查询用户的聊天会话列表
     * 
     * @param userId 用户ID
     * @return 聊天会话列表（按更新时间降序）
     */
    List<ChatMessage> getUserChatSessions(Long userId);
}
