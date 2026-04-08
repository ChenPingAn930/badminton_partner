package com.badminton.service.user.domain.dto;

import lombok.Data;

/**
 * 我的预约列表查询 DTO
 */
@Data
public class MyBookingQueryDTO {
    
    /**
     * 状态（1:已预约 2:已取消）
     */
    private Integer status;
    
    /**
     * 页码，默认 1
     */
    private Integer pageNum;
    
    /**
     * 每页大小，默认 10
     */
    private Integer pageSize;
}
