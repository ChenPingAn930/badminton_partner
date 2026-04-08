package com.badminton.service.order.service;

import com.badminton.service.order.domain.vo.CancelOrderResponseVO;

/**
 * 订单取消服务接口
 */
public interface OrderCancelService {
    
    /**
     * 取消订单
     * @param orderNo 订单号
     * @param token 用户登录令牌
     * @return 取消订单响应信息
     */
    CancelOrderResponseVO cancel(String orderNo, String token);
}
