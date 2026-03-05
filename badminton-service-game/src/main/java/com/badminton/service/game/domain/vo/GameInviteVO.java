package com.badminton.service.game.domain.vo;


import java.util.List;

/**
 * 约球 VO - 用于展示约球活动信息的视图对象
 * 包含活动基本信息、场地信息、参与人员信息等
 */
public class GameInviteVO {

    /**
     * 活动 ID
     * 约球活动 ID
     */
    private Long id;
//    /**
//     * 发起人 ID
//     * 发布该约球活动的用户 ID
//     */
//    private Long publisherId;
    
    /**
     * 发起人昵称
     * 发布该约球活动的用户昵称
     */
    private String publisherNickname;
    
    /**
     * 发起人头像 URL
     * 发布该约球活动的用户头像地址
     */
    private String publisherAvatarUrl;
    
    /**
     * 发起人等级
     * 发布该约球活动的用户等级
     */
    private Integer publisherLevel;
    
    /**
     * 活动标题
     * 约球活动的标题名称
     */
    private String title;
    
    /**
     * 活动内容
     * 约球活动的详细描述信息
     */
    private String content;
    
    /**
     * 活动日期
     * 约球活动举行的日期，格式：yyyy-MM-dd
     */
    private String gameDate;
    
    /**
     * 开始时间
     * 约球活动开始的具体时间，格式：HH:mm
     */
    private String startTime;
    
    /**
     * 结束时间
     * 约球活动结束的具体时间，格式：HH:mm
     */
    private String endTime;
    
    /**
     * 场地 ID
     * 预订的羽毛球场地 ID
     */
    private Long courtId;
    
    /**
     * 场地名称
     * 预订的羽毛球场地名称
     */
    private String courtName;
    
    /**
     * 场地地址
     * 预订的羽毛球场地的详细地址
     */
    private String courtAddress;
    
    /**
     * 最低等级要求
     * 参与活动用户的最低等级限制
     */
    private Integer minLevel;
    
    /**
     * 最高等级要求
     * 参与活动用户的最高等级限制
     */
    private Integer maxLevel;
    
    /**
     * 当前参与人数
     * 已报名参加活动的人数
     */
    private Integer currentParticipants;
    
    /**
     * 最大参与人数
     * 活动允许的最大报名人数
     */
    private Integer maxParticipants;
    
    /**
     * 活动状态
     * 约球活动的当前状态（如：招募中、已满员、已结束等）
     */
    private Integer status;
    
    /**
     * 封面媒体列表
     * 活动封面的图片或视频 URL 列表
     */
    private List<String> coverMedia;
    
//    /**
//     * 参与人员列表
//     * 已报名参加活动的所有人员信息
//     */
//    private List<ParticipantVO> participants;
    
    // Getter和Setter方法

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
//    public Long getPublisherId() {
//        return publisherId;
//    }
//
//    public void setPublisherId(Long publisherId) {
//        this.publisherId = publisherId;
//    }
    
    public String getPublisherNickname() {
        return publisherNickname;
    }
    
    public void setPublisherNickname(String publisherNickname) {
        this.publisherNickname = publisherNickname;
    }
    
    public String getPublisherAvatarUrl() {
        return publisherAvatarUrl;
    }
    
    public void setPublisherAvatarUrl(String publisherAvatarUrl) {
        this.publisherAvatarUrl = publisherAvatarUrl;
    }
    
    public Integer getPublisherLevel() {
        return publisherLevel;
    }
    
    public void setPublisherLevel(Integer publisherLevel) {
        this.publisherLevel = publisherLevel;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getGameDate() {
        return gameDate;
    }
    
    public void setGameDate(String gameDate) {
        this.gameDate = gameDate;
    }
    
    public String getStartTime() {
        return startTime;
    }
    
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
    
    public String getEndTime() {
        return endTime;
    }
    
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
    
    public Long getCourtId() {
        return courtId;
    }
    
    public void setCourtId(Long courtId) {
        this.courtId = courtId;
    }
    
    public String getCourtName() {
        return courtName;
    }
    
    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }
    
    public String getCourtAddress() {
        return courtAddress;
    }
    
    public void setCourtAddress(String courtAddress) {
        this.courtAddress = courtAddress;
    }
    
    public Integer getMinLevel() {
        return minLevel;
    }
    
    public void setMinLevel(Integer minLevel) {
        this.minLevel = minLevel;
    }
    
    public Integer getMaxLevel() {
        return maxLevel;
    }
    
    public void setMaxLevel(Integer maxLevel) {
        this.maxLevel = maxLevel;
    }
    
    public Integer getCurrentParticipants() {
        return currentParticipants;
    }
    
    public void setCurrentParticipants(Integer currentParticipants) {
        this.currentParticipants = currentParticipants;
    }
    
    public Integer getMaxParticipants() {
        return maxParticipants;
    }
    
    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public List<String> getCoverMedia() {
        return coverMedia;
    }
    
    public void setCoverMedia(List<String> coverMedia) {
        this.coverMedia = coverMedia;
    }
    
//    public List<ParticipantVO> getParticipants() {
//        return participants;
//    }
//
//    public void setParticipants(List<ParticipantVO> participants) {
//        this.participants = participants;
//    }
    
    /**
     * 参与者 VO - 用于展示活动参与者信息的视图对象
     */
    public static class ParticipantVO {
        
        /**
         * 用户 ID
         * 参与者的用户 ID
         */
        private Long userId;
        
        /**
         * 昵称
         * 参与者的昵称
         */
        private String nickname;
        
        /**
         * 头像 URL
         * 参与者的头像地址
         */
        private String avatarUrl;
        
        /**
         * 等级
         * 参与者的用户等级
         */
        private Integer level;
        
        /**
         * 加入时间
         * 参与者报名加入活动的时间
         */
        private String joinTime;
        
        // Getter和Setter方法
        public Long getUserId() {
            return userId;
        }
        
        public void setUserId(Long userId) {
            this.userId = userId;
        }
        
        public String getNickname() {
            return nickname;
        }
        
        public void setNickname(String nickname) {
            this.nickname = nickname;
        }
        
        public String getAvatarUrl() {
            return avatarUrl;
        }
        
        public void setAvatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
        }
        
        public Integer getLevel() {
            return level;
        }
        
        public void setLevel(Integer level) {
            this.level = level;
        }
        
        public String getJoinTime() {
            return joinTime;
        }
        
        public void setJoinTime(String joinTime) {
            this.joinTime = joinTime;
        }
    }
    
}
