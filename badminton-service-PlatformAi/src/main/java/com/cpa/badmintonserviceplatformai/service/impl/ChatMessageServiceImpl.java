package com.cpa.badmintonserviceplatformai.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cpa.badmintonserviceplatformai.entity.ChatMessage;
import com.cpa.badmintonserviceplatformai.mapper.ChatMessageMapper;
import com.cpa.badmintonserviceplatformai.service.ChatMessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 聊天消息Service实现类
 */
@Slf4j
@Service
public class ChatMessageServiceImpl extends ServiceImpl<ChatMessageMapper, ChatMessage> implements ChatMessageService {
    
    @Override
    public void saveUserMessage(String sessionId, Long userId, String content) {
        ChatMessage message = new ChatMessage();
        message.setSessionId(sessionId);
        message.setUserId(userId);
        message.setRole("user");
        message.setContent(content);
        message.setCreatedAt(LocalDateTime.now());
        message.setUpdatedAt(LocalDateTime.now());
        
        this.save(message);
        log.debug("保存用户消息成功，sessionId={}, messageId={}", sessionId, message.getId());
    }
    
    @Override
    public void saveAssistantMessage(String sessionId, Long userId, String content) {
        ChatMessage message = new ChatMessage();
        message.setSessionId(sessionId);
        message.setUserId(userId);
        message.setRole("assistant");
        message.setContent(content);
        message.setCreatedAt(LocalDateTime.now());
        message.setUpdatedAt(LocalDateTime.now());
        
        this.save(message);
        log.debug("保存AI回复消息成功，sessionId={}, messageId={}", sessionId, message.getId());
    }

    // 获取该会话的历史消息
    @Override
    public List<ChatMessage> getHistoryMessages(String sessionId) {
        LambdaQueryWrapper<ChatMessage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ChatMessage::getSessionId, sessionId)
               .orderByAsc(ChatMessage::getCreatedAt);
        
        List<ChatMessage> messages = this.list(wrapper);
        log.debug("查询会话历史消息，sessionId={}, 消息数量={}", sessionId, messages.size());
        return messages;
    }

    // 获取用户聊天会话列表
    @Override
    public List<ChatMessage> getUserChatSessions(Long userId) {
        // 查询该用户的所有消息，按更新时间降序排列
        LambdaQueryWrapper<ChatMessage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ChatMessage::getUserId, userId)
               .orderByDesc(ChatMessage::getUpdatedAt);
        
        List<ChatMessage> messages = this.list(wrapper);
        log.debug("查询用户聊天会话列表，userId={}, 消息数量={}", userId, messages.size());
        return messages;
    }
}
