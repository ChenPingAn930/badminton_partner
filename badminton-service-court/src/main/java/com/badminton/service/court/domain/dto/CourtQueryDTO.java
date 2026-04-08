package com.badminton.service.court.domain.dto;

import com.badminton.common.core.domain.dto.QueryDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 球馆查询 DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CourtQueryDTO extends QueryDTO {
    
    /**
     * 城市编号
     */
    private String citycode;
    
    /**
     * 球馆名称（模糊查询）
     */
    private String name;
}
