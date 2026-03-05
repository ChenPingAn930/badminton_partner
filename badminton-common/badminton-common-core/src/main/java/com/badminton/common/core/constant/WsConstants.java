package com.badminton.common.core.constant;


import java.time.Duration;

/**
 * WebSocket常量
 */
public interface WsConstants {
    /**
     * 心跳间隔（前端）：30秒
     */
    Duration HEARTBEAT_INTERVAL = Duration.ofSeconds(30);

    /**
     * 定时任务执行间隔：60秒
     */
    Duration TASK_INTERVAL = Duration.ofSeconds(60);

    /**
     * 心跳超时阈值：2分钟
     */
    Duration HEARTBEAT_TIMEOUT = Duration.ofMinutes(2);

    /**
     * 心跳消息类型
     */
    String MSG_TYPE_HEARTBEAT = "HEARTBEAT";

    /**
     * 业务消息类型
     */
    String MSG_TYPE_BUSINESS = "BUSINESS";
}
