package com.badminton.service.order.service;

import com.badminton.common.core.result.PageResult;
import com.badminton.service.order.domain.dto.OrderListQueryDTO;
import com.badminton.service.order.domain.vo.OrderDetailVO;
import com.badminton.service.order.domain.vo.OrderItemVO;

/**
 * 订单查询服务
 */
public interface OrderQueryService {
    
    /**
     * 获取订单列表（分页）
     *
     * @param token 用户令牌
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    PageResult<OrderItemVO> list(String token, OrderListQueryDTO queryDTO);
    
    /**
     * 获取订单详情
     *
     * @param orderNo 订单号
     * @param token 用户令牌
     * @return 订单详情
     */
    OrderDetailVO detail(String orderNo, String token);
}
