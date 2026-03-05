package com.badminton.service.game.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;

/**
 * 约球评论表
 */
@TableName("game_comments")
public class GameComment extends BaseEntity {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long inviteId;
    
    private Long userId;
    
    private Long parentId;
    
    private Long replyToUserId;
    
    private String content;
    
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
    
    public Long getParentId() {
        return parentId;
    }
    
    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }
    
    public Long getReplyToUserId() {
        return replyToUserId;
    }
    
    public void setReplyToUserId(Long replyToUserId) {
        this.replyToUserId = replyToUserId;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
}
