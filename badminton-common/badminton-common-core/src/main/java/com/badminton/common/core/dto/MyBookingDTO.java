package com.badminton.common.core.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 我的预约DTO（用于跨服务传输）
 */
@Data
public class MyBookingDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 预约ID
     */
    private Long id;
    
    /**
     * 订单号
     */
    private String orderNo;
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 场地ID
     */
    private Long courtCourtId;
    
    /**
     * 场地编号
     */
    private String courtNumber;
    
    /**
     * 球馆名称
     */
    private String courtName;
    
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
     * 状态：0-待支付 1-已预订 2-已取消
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    private String createdAt;
}
