package com.cpa.badmintonserviceplatformai.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * AI搜索帖子响应VO
 */
@Data
public class AiSearchPostResponseVO {
    
    /**
     * 总记录数
     */
    private Long total;
    
    /**
     * 当前页码
     */
    private Integer pageNum;
    
    /**
     * 每页数量
     */
    private Integer pageSize;
    
    /**
     * 约球帖子列表
     */
    private List<PostInfoVO> records;
    
    /**
     * 帖子信息VO
     */
    @Data
    public static class PostInfoVO {
        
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
         * 活动日期，格式yyyy-MM-dd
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
         * 场地名称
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
         * 发布者头像URL
         */
        private String publisherAvatarUrl;
        
        /**
         * 发布者等级
         */
        private Integer publisherLevel;
        
        /**
         * 城市
         */
        private String city;
        
        /**
         * 区县
         */
        private String district;
        
        /**
         * 封面媒体URL列表
         */
        private List<String> coverMedia;
    }
}
