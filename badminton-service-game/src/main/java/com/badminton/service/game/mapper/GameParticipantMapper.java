package com.badminton.service.game.mapper;

import com.badminton.service.game.entity.GameParticipant;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 约球参与者 Mapper
 */
@Mapper
public interface GameParticipantMapper extends BaseMapper<GameParticipant> {
    
}
