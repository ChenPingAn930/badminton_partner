package com.badminton.service.game.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;
import lombok.Data;

/**
 * 约球评论表
 */
@Data
@TableName("game_comments")
public class GameComment extends BaseEntity {
    // 主键
    @TableId(type = IdType.AUTO)
    private Long id;
    // 约球ID
    private Long inviteId;
    // 用户ID
    private Long userId;
    // 父评论ID
    private Long parentId;
    // 回复的用户ID
    private Long replyToUserId;
    // 评论内容
    private String content;
}
