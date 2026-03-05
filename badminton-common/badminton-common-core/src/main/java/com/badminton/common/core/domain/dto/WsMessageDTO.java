package com.badminton.common.core.domain.dto;

import lombok.Data;


/**
 * WebSocket通用消息体
 */
@Data
public class WsMessageDTO<T> {
    /**
     * 消息类型：HEARTBEAT/BUSINESS
     */
    private String type;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 消息内容
     */
    private T data;
}
