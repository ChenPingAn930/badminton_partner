package com.badminton.service.user.controller;

import com.badminton.service.user.WebSocket.WebSocketServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * WebSocket内部接口 Controller
 * 供其他微服务通过 Feign 调用推送消息
 */
@Slf4j
@RestController
@RequestMapping("/internal/websocket")
public class InternalWebSocketController {
    
    /**
     * 向指定用户推送WebSocket消息
     * @param userId 用户ID
     * @param message 消息内容
     */
    @PostMapping("/send")
    public void sendMessageToUser(@RequestParam("userId") Long userId, 
                                  @RequestParam("message") String message) {
        log.info("接收到WebSocket推送请求：userId={}, message={}", userId, message);
        try {
            WebSocketServer.sendMessageToUser(userId, message);
            log.info("WebSocket消息推送成功：userId={}", userId);
        } catch (Exception e) {
            log.error("WebSocket消息推送失败：userId={}, 原因：{}", userId, e.getMessage(), e);
        }
    }
}
