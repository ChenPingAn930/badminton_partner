package com.badminton.service.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.service.order.entity.CourtBooking;
import org.apache.ibatis.annotations.Mapper;

/**
 * 场地预约 Mapper 接口
 */
@Mapper
public interface CourtBookingMapper extends BaseMapper<CourtBooking> {
    
}
