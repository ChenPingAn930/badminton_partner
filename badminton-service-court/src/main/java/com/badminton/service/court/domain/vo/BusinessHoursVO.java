package com.badminton.service.court.domain.vo;

import lombok.Data;

/**
 * 营业时间 VO
 */
@Data
public class BusinessHoursVO {
    
    /**
     * 开始时间
     */
    private String start;
    
    /**
     * 结束时间
     */
    private String end;
}
