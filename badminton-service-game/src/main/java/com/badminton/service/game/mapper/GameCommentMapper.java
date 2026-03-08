package com.badminton.service.game.mapper;

import com.badminton.service.game.entity.GameComment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
    public interface GameCommentMapper extends BaseMapper<GameComment> {
    /**
     * 根据 ID 查询评论
     *
     * @param id 评论 ID
     * @return 评论
     */
    @Select("SELECT * FROM game_comments WHERE id = #{id}")
    GameComment selectById(Long id);
    
    /**
     * 锁定约球记录（使用行锁）
     *
     * @param inviteId 约球 ID
     * @return 约球 ID
     */
    Long lockInviteById(Long inviteId);
    
    /**
     * 保存评论
     *
     * @param comment 评论对象
     * @return 受影响行数
     */
    Integer insertComment(GameComment comment);
}
