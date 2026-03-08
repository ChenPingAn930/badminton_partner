package com.badminton.service.game.service;

import com.badminton.common.core.domain.dto.QueryDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.service.game.domain.dto.PublishCommentDTO;
import com.badminton.service.game.domain.vo.GameCommentVo;

public interface GameCommentService {
    /**
     * 获取评论列表
     *
     * @param inviteId 约球 ID
     * @param queryDTO 查询条件
     * @return 评论列表
     */
    PageResult<GameCommentVo> list(Long inviteId, QueryDTO queryDTO);

    /**
     * 发表评论
     *
     * @param publishCommentDTO 发表评论的参数
     * @param token
     * @return 评论ID
     */
    Integer publish(PublishCommentDTO publishCommentDTO, String token);
}
