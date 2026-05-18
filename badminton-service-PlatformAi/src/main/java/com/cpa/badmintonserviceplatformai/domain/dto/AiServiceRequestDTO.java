package com.cpa.badmintonserviceplatformai.domain.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * AI服务请求DTO
 */
@Data
public class AiServiceRequestDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 消息内容
     */
    private String message;
    
    /**
     * 会话ID
     */
    private String chatid;
}