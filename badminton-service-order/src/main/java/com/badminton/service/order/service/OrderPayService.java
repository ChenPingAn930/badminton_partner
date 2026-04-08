package com.badminton.service.order.service;

import com.badminton.service.order.domain.dto.PayOrderDTO;

/**
 * 订单支付服务接口
 */
public interface OrderPayService {
    
    /**
     * 支付订单
     * @param orderNo 订单号
     * @param payOrderDTO 支付请求参数
     * @param token 用户登录令牌
     * @return 影响行数
     */
    Integer pay(String orderNo, PayOrderDTO payOrderDTO, String token);
}
