package com.badminton.service.notification.domain.dto;

import com.badminton.common.core.domain.dto.QueryDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 消息列表查询 DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class NotificationQueryDTO extends QueryDTO {
    
    /**
     * 消息类型（可选）
     * 1=系统通知 2=约球通知 3=互动通知
     */
    private Integer type;
    
    /**
     * 是否已读（0:未读 1:已读，可选）
     */
    private Integer isRead;
}
