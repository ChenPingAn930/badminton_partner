package com.badminton.service.court.domain.vo;

import lombok.Data;

/**
 * 时间段 VO
 */
@Data
public class TimeSlotVO {
    
    /**
     * 开始时间
     */
    private String startTime;
    
    /**
     * 结束时间
     */
    private String endTime;
    
    /**
     * 状态（0:空闲 1:已预订 2:维修中 3:不可用）
     */
    private Integer status;
}
