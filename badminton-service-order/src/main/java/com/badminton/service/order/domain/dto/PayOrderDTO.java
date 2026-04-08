package com.badminton.service.order.domain.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 支付订单请求 DTO
 * 
 * @author badminton-platform
 */
@Data
public class PayOrderDTO {
    
    /**
     * 支付方式
     * alipay: 支付宝
     * wechat: 微信
     */
    @NotBlank(message = "支付方式不能为空")
    private String payType;
}
