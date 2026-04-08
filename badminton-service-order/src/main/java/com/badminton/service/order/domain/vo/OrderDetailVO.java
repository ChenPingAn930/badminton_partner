package com.badminton.service.order.domain.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 订单详情响应 VO
 */
@Data
public class OrderDetailVO {
    
    /**
     * 订单 ID
     */
    private Long id;
    
    /**
     * 订单号
     */
    private String orderNo;
    
    /**
     * 球馆场地 ID
     */
    private Long courtCourtId;
    
    /**
     * 球馆名称
     */
    private String courtName;
    
    /**
     * 场地编号
     */
    private String courtNumber;
    
    /**
     * 预订日期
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
     * 订单总价
     */
    private BigDecimal totalPrice;
    
    /**
     * 订单状态（0:待支付 1:已支付 2:已取消 3:已退款 4:已完成）
     */
    private Integer status;
    
    /**
     * 下单时间
     */
    private String orderTime;
    
    /**
     * 支付时间
     */
    private String payTime;
}
