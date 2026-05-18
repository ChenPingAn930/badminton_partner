package com.badminton.common.core.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 发布约球通用DTO
 * 用于AI工具调用和其他服务发布约球
 */
@Data
public class PublishGameDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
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
     * 球馆ID
     */
    private Long courtId;
    
    /**
     * 最低等级要求
     */
    private Integer minLevel;
    
    /**
     * 最高等级要求
     */
    private Integer maxLevel;
    
    /**
     * 最大参与人数
     */
    private Integer maxParticipants;
    
    /**
     * 封面媒体列表（图片/视频URL）
     */
    private List<String> coverMedia;
}
