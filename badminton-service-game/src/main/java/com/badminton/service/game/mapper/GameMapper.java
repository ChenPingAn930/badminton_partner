package com.badminton.service.game.mapper;

import com.badminton.service.game.entity.GameComment;
import com.badminton.service.game.entity.GameInvite;
import com.badminton.service.game.entity.GameParticipant;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface GameMapper extends BaseMapper<GameInvite> {

    //加入约球 - 返回受影响的行数
    Integer join(@Param("inviteId") Long inviteId, @Param("userId") Long userId);

    //退出约球 - 使用行锁防止并发问题
    Integer quit(@Param("inviteId") Long inviteId, @Param("userId") Long userId);
    
    //重置参与人数为 0（取消约球时使用）- 带行锁保护
    Integer resetParticipantCount(@Param("inviteId") Long inviteId);

}
