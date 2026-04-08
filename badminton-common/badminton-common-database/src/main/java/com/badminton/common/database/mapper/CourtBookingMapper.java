package com.badminton.common.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.common.database.entity.CourtBooking;
import org.apache.ibatis.annotations.Mapper;

/**
 * 场地预约 Mapper 接口
 */
@Mapper
public interface CourtBookingMapper extends BaseMapper<CourtBooking> {
    
}
