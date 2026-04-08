package com.badminton.common.core.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 场地 DTO
 * 用于服务间调用，避免直接依赖 Entity
 */
@Data
public class CourtCourtDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 场地ID
     */
    private Long id;
    
    /**
     * 球馆 ID
     */
    private Long courtId;
    
    /**
     * 场地编号
     */
    private String courtNumber;
    
    /**
     * 状态
     */
    private Integer status;
}
