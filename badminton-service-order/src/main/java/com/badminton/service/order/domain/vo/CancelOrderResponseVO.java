package com.badminton.service.order.domain.vo;

import lombok.Data;

/**
 * 取消订单响应 VO
 * 
 * @author badminton-platform
 */
@Data
public class CancelOrderResponseVO {
    
    /**
     * 订单号
     */
    private String orderNo;
    
    /**
     * 订单状态（2:已取消）
     */
    private Integer status;
}
