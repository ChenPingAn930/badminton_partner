package com.badminton.service.order.service;

import com.badminton.service.order.domain.dto.CreateOrderDTO;
import com.badminton.service.order.domain.vo.CreateOrderResponseVO;

public interface CerateOderService {
    /**
     * 创建订单
     * @param createOrderDTO 创建订单请求参数
     * @param token 用户登录令牌
     * @return 订单响应信息
     */
    CreateOrderResponseVO create(CreateOrderDTO createOrderDTO, String token);
}
