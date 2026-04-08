package com.badminton.service.user.domain.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 我的预约列表 VO
 */
@Data
public class MyBookingVO {
    
    /**
     * 预约 ID
     */
    private Long id;
    
    /**
     * 球馆名称
     */
    private String courtName;
    
    /**
     * 场地编号
     */
    private String courtNumber;
    
    /**
     * 预约日期
     */
    private String bookingDate;
    
    /**
     * 开始时间
     */
    private String startTime;
    
    /**
     * 结束时间
     */
    private String endTime;
    
    /**
     * 总价
     */
    private BigDecimal totalPrice;
    
    /**
     * 状态（1:已预约 2:已取消）
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    private String createdAt;
}
