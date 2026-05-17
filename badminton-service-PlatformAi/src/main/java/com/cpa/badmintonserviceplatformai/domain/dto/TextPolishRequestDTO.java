package com.cpa.badmintonserviceplatformai.domain.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * AI文本润色请求DTO
 */
@Data
public class TextPolishRequestDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 需要润色的原始文本
     */
    private String text;
}
