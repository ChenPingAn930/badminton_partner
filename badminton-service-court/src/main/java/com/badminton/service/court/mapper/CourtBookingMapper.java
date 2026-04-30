package com.badminton.service.court.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.service.court.entity.CourtBooking;
import org.apache.ibatis.annotations.Mapper;

/**
 * 场地预约 Mapper 接口
 */
@Mapper
public interface CourtBookingMapper extends BaseMapper<CourtBooking> {
    
}
