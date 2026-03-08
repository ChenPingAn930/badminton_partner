package com.badminton.common.core.domain.dto;

import lombok.Data;

@Data
public class QueryDTO {
    // 页码
    private Integer pageNum;
    // 每页大小
    private Integer pageSize;
}
