package com.badminton.service.notification.service.impl;

import com.badminton.common.core.domain.dto.UserOnlineStatusDTO;
import com.badminton.service.notification.entity.Message;
import com.badminton.service.notification.mapper.MessageMapper;
import com.badminton.service.notification.service.GameNotificationService;
import com.badminton.service.user.WebSocket.WebSocketServer;
import com.badminton.service.user.service.UserOnlineService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j  // 使用 SLF4J 日志
public class GameNotificationServiceimpl implements GameNotificationService {
    @Autowired
    private MessageMapper messageMapper;
    @Autowired
    private UserOnlineService userOnlineService;
    // ===== 2. 完整的通用推送方法（修复参数+补全逻辑）=====
    /**
     * 通用推送方法（新手友好版）
     * @param userId 接收消息的用户ID
     * @param type 消息类型（1=系统通知 2=约球通知 3互动通知）
     * @param title 消息标题
     * @param content 消息内容
     * @param relatedId 关联业务ID（如约球ID）
     * @param relatedType 关联业务类型（如game_cancel）
     */
    public void pushNotification(Long userId, Integer type, String title, String content, Long relatedId, String relatedType) {
        // 步骤 1：校验参数（新手必加，避免空指针）
        if (userId == null || type == null || title == null || content == null) {
            log.warn("推送参数不全！userId={}, title={}", userId, title);
            return;
        }
    
        // 步骤 2：写入消息表（离线用户后续拉取）
        Message message = new Message();
        message.setUserId(userId);
        message.setType(type);
        message.setTitle(title);
        message.setContent(content);
        message.setRelatedId(relatedId);
        message.setRelatedType(relatedType);
        message.setIsRead(0); // 0=未读
        try {
            messageMapper.insert(message); // 调用 Mapper 插入消息
            log.info("用户{}的消息已写入数据库：{}", userId, title);
        } catch (Exception e) {
            // 新手容错：打印错误，不中断程序
            log.error("写入消息表失败！用户ID={}，原因：{}", userId, e.getMessage(), e);
            return;
        }
    
        // 步骤 3：查询用户在线状态（直接调用用户模块 Service）
        UserOnlineStatusDTO statusDTO = null;
        try {
            statusDTO = userOnlineService.getOnlineStatus(userId);
        } catch (Exception e) {
            log.error("查询用户{}在线状态失败：{}", userId, e.getMessage(), e);
            return;
        }
    
        // 步骤 4：在线则推 WS，离线则跳过（消息已存库）
        if (statusDTO != null && statusDTO.getOnlineStatus() == 1) {
            WebSocketServer.sendMessageToUser(userId, content);
            log.info("用户{}在线，已推送实时消息：{}", userId, content);
        } else {
            log.info("用户{}离线，消息已存库（上线后拉取）", userId);
        }
    }
}
