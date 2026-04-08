package com.badminton.common.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 推送通知请求DTO
 * 用于微服务间通过Feign调用通知服务
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PushNotificationRequest {
    /**
     * 接收通知的用户ID
     */
    private Long userId;
    
    /**
     * 通知类型
     * 1-系统通知, 2-约球通知, 3-评论通知, 4-好友通知等
     */
    private Integer type;
    
    /**
     * 通知标题
     */
    private String title;
    
    /**
     * 通知内容
     */
    private String content;
    
    /**
     * 关联的业务ID(如约球ID、评论ID等)
     */
    private Long relatedId;
    
    /**
     * 关联的业务类型(如"GAME_INVITE"、"COMMENT"等)
     */
    private String relatedType;
}
