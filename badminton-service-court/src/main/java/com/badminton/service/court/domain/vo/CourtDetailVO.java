package com.badminton.service.court.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * 球场详情 VO（包含时间段信息）
 */
@Data
public class CourtDetailVO {
    
    /**
     * 球场 ID
     */
    private Long id;
    
    /**
     * 球场编号
     */
    private String courtNumber;
    
    /**
     * 状态（1:可用 0:不可用）
     */
    private Integer status;
    
    /**
     * 时间段列表
     */
    private List<TimeSlotVO> timeSlots;
}
