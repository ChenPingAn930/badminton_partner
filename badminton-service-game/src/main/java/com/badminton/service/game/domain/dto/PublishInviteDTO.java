package com.badminton.service.game.domain.dto;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 发布约球DTO
 */
public class PublishInviteDTO {
    
    @NotBlank(message = "约球标题不能为空")
    private String title;
    
    private String content;
    
    @NotBlank(message = "约球日期不能为空")
    private String gameDate;
    
    @NotBlank(message = "开始时间不能为空")
    private String startTime;
    
    @NotBlank(message = "结束时间不能为空")
    private String endTime;
    
    private Long courtId;
    
    @NotNull(message = "最低等级要求不能为空")
    private Integer minLevel;
    
    private Integer maxLevel;
    
    @NotNull(message = "当前参与人数不能为空")
    private Integer currentParticipants;
    
    @NotNull(message = "人数上限不能为空")
    private Integer maxParticipants;
    
    private List<String> coverMedia;
    
    // Getter和Setter方法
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
    
    public List<String> getCoverMedia() {
        return coverMedia;
    }
    
    public void setCoverMedia(List<String> coverMedia) {
        this.coverMedia = coverMedia;
    }
    
}
