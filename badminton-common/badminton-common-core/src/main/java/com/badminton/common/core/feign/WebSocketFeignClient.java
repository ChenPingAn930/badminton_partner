package com.badminton.common.core.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * WebSocket推送 Feign 客户端
 * 供其他服务调用 user-service 的 WebSocket 推送功能
 */
@FeignClient(name = "user-service", path = "/internal/websocket", contextId = "websocketFeignClient")
public interface WebSocketFeignClient {
    
    /**
     * 向指定用户推送WebSocket消息
     * @param userId 用户ID
     * @param message 消息内容
     */
    @PostMapping("/send")
    void sendMessageToUser(@RequestParam("userId") Long userId, 
                          @RequestParam("message") String message);
}
