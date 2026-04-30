package com.badminton.common.core.dto;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 场地预约信息 DTO - 用于 Feign 跨服务调用
 */
@Data
public class CourtBookingDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 预约ID
     */
    private Long id;
    
    /**
     * 场地 ID
     */
    private Long courtCourtId;
    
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
     * 用户 ID
     */
    private Long userId;
    
    /**
     * 状态（0:空闲 1:已预订 2:维修中 3:不可用）
     */
    private Integer status;

    /**
     * 总价
     */
    private BigDecimal totalPrice;

    /**
     * 订单号
     */
    private String orderNo;
}
