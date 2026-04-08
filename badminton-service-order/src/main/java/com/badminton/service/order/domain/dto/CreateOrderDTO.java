package com.badminton.service.order.domain.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 创建订单请求 DTO
 * 
 * @author badminton-platform
 */
@Data
public class CreateOrderDTO {
    
    /**
     * 场地 ID
     */
    @NotNull(message = "场地 ID 不能为空")
    private Long courtCourtId;

    /**
     * 球馆 ID
     */
    @NotNull(message = "球馆 ID 不能为空")
    private Long courtId;
    /**
     * 预约日期 (yyyy-MM-dd)
     */
    @NotBlank(message = "预约日期不能为空")
    private String bookingDate;
    
    /**
     * 开始时间 (HH:mm)
     */
    @NotBlank(message = "开始时间不能为空")
    private String startTime;
    
    /**
     * 结束时间 (HH:mm)
     */
    @NotBlank(message = "结束时间不能为空")
    private String endTime;
}
