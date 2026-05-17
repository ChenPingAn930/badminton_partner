package com.cpa.badmintonserviceplatformai.domain.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * AI文本润色响应VO
 */
@Data
public class TextPolishResponseVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 原始文本
     */
    private String originalText;
    
    /**
     * 润色后的文本
     */
    private String polishedText;
}
