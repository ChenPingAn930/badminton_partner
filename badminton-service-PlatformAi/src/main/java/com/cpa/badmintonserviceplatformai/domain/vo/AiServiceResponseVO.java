package com.cpa.badmintonserviceplatformai.domain.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * AI服务响应VO
 */
@Data
public class AiServiceResponseVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * AI回复内容
     */
    private String response;
}