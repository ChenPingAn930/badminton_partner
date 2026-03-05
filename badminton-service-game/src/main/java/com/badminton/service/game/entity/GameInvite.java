package com.badminton.service.game.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;

import java.util.List;

/**
 * 约球主表
 */
@TableName(value = "game_invites", autoResultMap = true)
public class GameInvite extends BaseEntity {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    // 发布者 ID
    private Long publisherId;
    
    private String title;
    
    private String content;
    
    private String gameDate;
    
    private String startTime;
    
    private String endTime;
    
    private Long courtId;
    
    private Integer minLevel;
    
    private Integer maxLevel;
    
    private Integer currentParticipants;
    
    private Integer maxParticipants;
    
    private Integer status;
    
    /**
     * 省级行政单位
     */
    private String province;
    
    /**
     * 市级行政单位
     */
    private String city;
    
    /**
     * 区级行政单位
     */
    private String district;

    /**
     * 城市编号
     */
    private String CityCode;

    /**
     * 封面媒体列表
     * 活动封面的图片或视频 URL 列表
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> coverMedia;
    
    // Getter 和 Setter 方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getPublisherId() {
        return publisherId;
    }
    
    public void setPublisherId(Long publisherId) {
        this.publisherId = publisherId;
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
    
    public String getProvince() {
        return province;
    }
    
    public void setProvince(String province) {
        this.province = province;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getDistrict() {
        return district;
    }
    
    public void setDistrict(String district) {
        this.district = district;
    }

    public String getCityCode() {
        return CityCode;
    }

    public void setCityCode(String cityCode) {
        CityCode = cityCode;
    }

    public List<String> getCoverMedia() {
        return coverMedia;
    }

    public void setCoverMedia(List<String> coverMedia) {
        this.coverMedia = coverMedia;
    }
    
}
