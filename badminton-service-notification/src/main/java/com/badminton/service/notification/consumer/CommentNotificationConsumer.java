package com.badminton.service.notification.consumer;

import com.badminton.common.core.dto.PushNotificationRequest;
import com.badminton.service.notification.service.GameNotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 评论通知消费者
 * 接收来自 game-service 的评论通知消息，
 * 然后调用 pushNotification 进行：
 * 1. 消息持久化（保存到 messages 表）
 * 2. 实时推送（如果用户在线，通过 WebSocket 推送）
 */
@Slf4j
@Component
public class CommentNotificationConsumer {
    
    @Autowired
    private GameNotificationService gameNotificationService;
    
    /**
     * 监听评论通知队列（自动 ACK 模式）
     * Spring AMQP 会在方法成功执行后自动确认消息
     * 如果方法抛出异常，消息会自动重新入队
     * 
     * @param request 通知请求对象
     */
    @RabbitListener(queues = "notification.comment.queue")
    public void handleCommentNotification(PushNotificationRequest request) {
        try {
            log.info("收到评论通知消息：userId={}, type={}, title={}", 
                    request.getUserId(), request.getType(), request.getTitle());
            
            // 调用统一的通知推送方法（包含持久化 + 实时推送）
            gameNotificationService.pushNotification(
                request.getUserId(),
                request.getType(),
                request.getTitle(),
                request.getContent(),
                request.getRelatedId(),
                request.getRelatedType()
            );
            
            log.info("评论通知处理完成，userId={}", request.getUserId());
        } catch (Exception e) {
            log.error("处理评论通知消息异常，userId={}", request.getUserId(), e);
            // 抛出异常，Spring AMQP 会自动将消息重新入队
            throw e;
        }
    }
}
