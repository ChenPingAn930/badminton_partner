package com.badminton.service.game.domain.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 发布约球评论请求 DTO
 */
@Data
public class PublishCommentDTO {
    
    /**
     * 约球 ID
     */
    @NotNull(message = "约球 ID 不能为空")
    private Long inviteId;
    
    /**
     * 评论内容
     */
    @NotBlank(message = "评论内容不能为空")
    private String content;
    
    /**
     * 父评论 ID（一级评论时为 0）
     */
    private Long parentId;
    
    /**
     * 回复的用户 ID（二级回复时自动填充，无需前端传递）
     */
    private Long replyToUserId;
}
