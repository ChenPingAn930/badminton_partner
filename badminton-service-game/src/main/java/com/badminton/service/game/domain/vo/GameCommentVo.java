package com.badminton.service.game.domain.vo;

import com.badminton.common.core.domain.vo.UserSimpleVO;
import lombok.Data;

import java.util.Date;
@Data
public class GameCommentVo {

        private Long id;
        private Long inviteId;

        // 用户信息（敏感字段封装）
        private UserSimpleVO user;

        // 父评论 ID（0=一级评论）
        private Long parentId;

        // 回复的用户 ID
        private Long replyToUserId;

        // 回复的用户信息（二级回复时才有）
        private UserSimpleVO replyToUser;

        private String content;
        private Date createdAt;

        // 扩展字段
        private Boolean isLiked;  // 是否点赞
        private Integer likeCount;  // 点赞数

}
