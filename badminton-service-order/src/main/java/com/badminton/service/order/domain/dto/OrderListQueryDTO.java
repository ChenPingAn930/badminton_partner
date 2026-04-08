package com.badminton.service.order.domain.dto;

import com.badminton.common.core.domain.dto.QueryDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 订单列表查询 DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OrderListQueryDTO extends QueryDTO {
    
    /**
     * 订单状态（0:待支付 1:已支付 2:已取消 3:已退款 4:已完成）
     */
    private Integer status;
}
