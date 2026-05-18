package com.badminton.common.core.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 约球查询通用DTO
 * 用于AI工具调用和其他服务查询约球列表
 */
@Data
public class GameQueryDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 城市编号
     */
    private String cityCode;
    
    /**
     * 日期，格式yyyy-MM-dd
     */
    private String gameDate;
    
    /**
     * 最低等级要求
     */
    private Integer minLevel;
    
    /**
     * 最高等级要求
     */
    private Integer maxLevel;
    
    /**
     * 页码
     */
    private Integer pageNum = 1;
    
    /**
     * 每页大小
     */
    private Integer pageSize = 10;
}
