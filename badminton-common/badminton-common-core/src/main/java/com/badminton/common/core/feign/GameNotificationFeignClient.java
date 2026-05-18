package com.badminton.common.core.feign;

import com.badminton.common.core.dto.PushNotificationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 通知服务 Feign 客户端
 */
@FeignClient(name = "notification-service", path = "/internal/notification", contextId = "gameNotificationFeignClient")
public interface GameNotificationFeignClient {
    
    /**
     * 推送通知（通用推送方法）
     * 
     * @param request 推送请求参数
     */
    @PostMapping("/push")
    void pushNotification(@RequestBody PushNotificationRequest request);
}
