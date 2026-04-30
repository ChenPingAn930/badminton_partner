package com.badminton.service.court.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.service.court.entity.Court;
import org.apache.ibatis.annotations.Mapper;

/**
 * 球馆 Mapper
 */
@Mapper
public interface CourtMapper extends BaseMapper<Court> {
    
}
