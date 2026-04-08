package com.badminton.service.notification.controller;

import com.badminton.common.core.dto.PushNotificationRequest;
import com.badminton.service.notification.service.GameNotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 通知服务内部接口 Controller
 * 供其他微服务通过 Feign 调用
 */
@Slf4j
@RestController
@RequestMapping("/internal/notification")
public class InternalNotificationController {
    
    @Autowired
    private GameNotificationService gameNotificationService;
    
    /**
     * 推送通知（供其他微服务调用）
     * 
     * @param request 推送请求参数
     */
    @PostMapping("/push")
    public void pushNotification(@RequestBody PushNotificationRequest request) {
        log.info("接收到推送通知请求：userId={}, type={}, title={}", 
                request.getUserId(), request.getType(), request.getTitle());
        
        gameNotificationService.pushNotification(
                request.getUserId(),
                request.getType(),
                request.getTitle(),
                request.getContent(),
                request.getRelatedId(),
                request.getRelatedType()
        );
        
        log.info("推送通知完成：userId={}", request.getUserId());
    }
}
