package com.badminton.service.order.domain.vo;

import lombok.Data;

/**
 * 订单创建响应 VO
 */
@Data
public class CreateOrderResponseVO {
    
    /**
     * 订单号
     */
    private String orderNo;
    
    /**
     * 订单总价
     */
    private Double totalPrice;
    
    /**
     * 支付截止时间（格式：yyyy-MM-dd HH:mm:ss）
     */
    private String payTimeout;
}
