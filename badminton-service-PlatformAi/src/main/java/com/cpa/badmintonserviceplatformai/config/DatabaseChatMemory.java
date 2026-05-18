package com.cpa.badmintonserviceplatformai.config;

import com.cpa.badmintonserviceplatformai.controller.PlatformAiController;
import com.cpa.badmintonserviceplatformai.entity.ChatMessage;
import com.cpa.badmintonserviceplatformai.service.ChatMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 基于数据库的聊天记忆实现
 * 将聊天记录持久化到MySQL数据库，支持长期保存和跨会话恢复
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DatabaseChatMemory implements ChatMemory {
    
    private final ChatMessageService chatMessageService;
    // 添加消息
    @Override
    public void add(String conversationId, List<Message> messages) {
        if (messages == null || messages.isEmpty()) {
            return;
        }
        
        // 设计意图：Spring AI 的 MessageChatMemoryAdvisor 在处理消息时会创建新的 Message 对象，
        // 但不会复制 UserMessage 的 metadata，导致从 metadata 获取 userId 为 null。
        // 因此改为从 Controller 的 ThreadLocal 中获取 userId。
        Long userId = PlatformAiController.USER_ID_CONTEXT.get();
        
        // 批量保存消息到数据库
        for (Message message : messages) {
            String role = getMessageRole(message);
            String content = getTextContent(message);
            
            if ("user".equals(role)) {
                chatMessageService.saveUserMessage(conversationId, userId, content);
            } else if ("assistant".equals(role)) {
                chatMessageService.saveAssistantMessage(conversationId, userId, content);
            }
        }
    }
    // 获取历史消息
    @Override
    public List<Message> get(String conversationId, int lastN) {
        //判断lastN数量是否为空或者小于等于0
        if (lastN <= 0) {
            lastN=Integer.MAX_VALUE;
        }
        // 从数据库查询历史消息
        List<ChatMessage> dbMessages = chatMessageService.getHistoryMessages(conversationId);
        
        // 限制返回的消息数量
        if (lastN > 0 && dbMessages.size() > lastN) {
            dbMessages = dbMessages.subList(dbMessages.size() - lastN, dbMessages.size());
        }
        
        // 转换为Spring AI的Message对象
        List<Message> messages = dbMessages.stream()
                .map(this::convertToMessage)
                .collect(Collectors.toList());
        
        log.debug("从数据库加载聊天历史，conversationId={}, 消息数量={}", conversationId, messages.size());
        return messages;
    }
    
    @Override
    public void clear(String conversationId) {
        // 清空指定会话的所有消息
        List<ChatMessage> messages = chatMessageService.getHistoryMessages(conversationId);
        if (!messages.isEmpty()) {
            List<Long> ids = messages.stream()
                    .map(ChatMessage::getId)
                    .collect(Collectors.toList());
            chatMessageService.removeByIds(ids);
            log.info("清空聊天历史，conversationId={}, 删除消息数量={}", conversationId, ids.size());
        }
    }
    
    /**
     * 获取消息角色
     */
    private String getMessageRole(Message message) {
        if (message instanceof UserMessage) {
            return "user";
        } else if (message instanceof AssistantMessage) {
            return "assistant";
        } else if (message instanceof SystemMessage) {
            return "system";
        }
        return "unknown";
    }
    
    /**
     * 获取消息文本内容
     */
    private String getTextContent(Message message) {
        if (message.getText() != null) {
            return message.getText();
        }
        return "";
    }
    
    /**
     * 从 Message 的 metadata 中获取 userId
     */
    private Long getUserIdFromMetadata(Message message) {
        try {
            if (message.getMetadata() != null && message.getMetadata().containsKey("userId")) {
                Object userIdObj = message.getMetadata().get("userId");
                if (userIdObj instanceof Long) {
                    return (Long) userIdObj;
                } else if (userIdObj instanceof Integer) {
                    return ((Integer) userIdObj).longValue();
                } else if (userIdObj instanceof String) {
                    return Long.parseLong((String) userIdObj);
                }
            }
        } catch (Exception e) {
            log.warn("从 metadata 中获取 userId 失败: {}", e.getMessage());
        }
        return null;
    }
    
    /**
     * 将数据库消息转换为Spring AI Message对象
     */
    private Message convertToMessage(ChatMessage chatMessage) {
        String role = chatMessage.getRole();
        String content = chatMessage.getContent();
        
        if ("user".equals(role)) {
            return new UserMessage(content);
        } else if ("assistant".equals(role)) {
            return new AssistantMessage(content);
        } else if ("system".equals(role)) {
            return new SystemMessage(content);
        }
        
        // 默认返回UserMessage
        return new UserMessage(content);
    }
}
