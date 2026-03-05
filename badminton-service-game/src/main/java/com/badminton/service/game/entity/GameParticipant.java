package com.badminton.service.game.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 约球成员表
 */
@TableName("game_participants")
public class GameParticipant implements Serializable {
    
    @TableId(type = IdType.AUTO)

    private Long id;

    // 约球ID
    private Long inviteId;
    // 用户ID
    private Long userId;
    // 加入时间
    private Date joinTime;
    // 状态
    private Integer status;
    
    // 创建时间（数据库无此字段，仅用于兼容）
    @TableField(exist = false)
    private Date createdAt;
    
    // 更新时间（数据库无此字段，仅用于兼容）
    @TableField(exist = false)
    private Date updatedAt;
    
    // Getter和Setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getInviteId() {
        return inviteId;
    }
    
    public void setInviteId(Long inviteId) {
        this.inviteId = inviteId;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public Date getJoinTime() {
        return joinTime;
    }
    
    public void setJoinTime(Date joinTime) {
        this.joinTime = joinTime;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public Date getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    public Date getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
    
}
