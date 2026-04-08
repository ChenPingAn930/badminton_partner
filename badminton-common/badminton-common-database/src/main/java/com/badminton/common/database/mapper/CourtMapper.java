package com.badminton.common.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.common.database.entity.Court;
import org.apache.ibatis.annotations.Mapper;

/**
 * 球馆 Mapper
 */
@Mapper
public interface CourtMapper extends BaseMapper<Court> {
    
}
