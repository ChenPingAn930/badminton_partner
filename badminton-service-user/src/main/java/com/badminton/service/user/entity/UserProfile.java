package com.badminton.service.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;

import java.math.BigDecimal;

/**
 * 用户扩展信息表（战绩）
 */
@TableName("user_profiles")
public class UserProfile extends BaseEntity {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long userId;
    
    private Integer totalMatches;
    
    private Integer winCount;
    
    private BigDecimal winRate;
    
    private String preferredTime;
    
    private String preferredCourts;
    
    // Getter和Setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public Integer getTotalMatches() {
        return totalMatches;
    }
    
    public void setTotalMatches(Integer totalMatches) {
        this.totalMatches = totalMatches;
    }
    
    public Integer getWinCount() {
        return winCount;
    }
    
    public void setWinCount(Integer winCount) {
        this.winCount = winCount;
    }
    
    public BigDecimal getWinRate() {
        return winRate;
    }
    
    public void setWinRate(BigDecimal winRate) {
        this.winRate = winRate;
    }
    
    public String getPreferredTime() {
        return preferredTime;
    }
    
    public void setPreferredTime(String preferredTime) {
        this.preferredTime = preferredTime;
    }
    
    public String getPreferredCourts() {
        return preferredCourts;
    }
    
    public void setPreferredCourts(String preferredCourts) {
        this.preferredCourts = preferredCourts;
    }
    
}
