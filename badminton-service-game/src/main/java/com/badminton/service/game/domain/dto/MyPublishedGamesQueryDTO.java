package com.badminton.service.game.domain.dto;

import lombok.Data;

/**
 * 我发布的约球列表查询 DTO
 */
@Data
public class MyPublishedGamesQueryDTO {
    
    /**
     * 状态（1:进行中 2:已满员 3:已取消 4:已完成）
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
