package com.badminton.service.court.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * 球馆预订信息 VO（用于返回球馆预订日期和场地信息）
 */
@Data
public class CourtBookingVO {
    
    /**
     * 球馆 ID
     */
    private Long courtId;
    
    /**
     * 球馆名称
     */
    private String courtName;
    
    /**
     * 预订日期
     */
    private String bookingDate;
    
    /**
     * 营业时间
     */
    private BusinessHoursVO businessHours;
    
    /**
     * 球场列表
     */
    private List<CourtDetailVO> courts;
}
