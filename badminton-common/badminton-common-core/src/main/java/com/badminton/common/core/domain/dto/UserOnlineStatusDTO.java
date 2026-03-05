package com.badminton.common.core.domain.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserOnlineStatusDTO {
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 在线状态：0-离线 1-在线
     */
    private Integer onlineStatus;

    /**
     * 最后心跳时间
     */
    private LocalDateTime lastHeartbeatTime;
}
