package com.badminton.common.core.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 约球信息通用DTO
 * 用于AI工具调用和其他服务获取约球信息
 */
@Data
public class GameInfoDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 约球ID
     */
    private Long id;
    
    /**
     * 标题
     */
    private String title;
    
    /**
     * 内容描述
     */
    private String content;
    
    /**
     * 日期，格式yyyy-MM-dd
     */
    private String gameDate;
    
    /**
     * 开始时间，格式HH:mm
     */
    private String startTime;
    
    /**
     * 结束时间，格式HH:mm
     */
    private String endTime;
    
    /**
     * 球馆名称
     */
    private String courtName;
    
    /**
     * 当前参与人数
     */
    private Integer currentParticipants;
    
    /**
     * 最大参与人数
     */
    private Integer maxParticipants;
    
    /**
     * 最低等级要求
     */
    private Integer minLevel;
    
    /**
     * 最高等级要求
     */
    private Integer maxLevel;
    
    /**
     * 发布者昵称
     */
    private String publisherNickname;
    
    /**
     * 发布者等级
     */
    private Integer publisherLevel;
}
