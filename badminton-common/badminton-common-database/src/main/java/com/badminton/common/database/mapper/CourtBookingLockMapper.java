package com.badminton.common.database.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.badminton.common.database.entity.CourtBookingLock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;

/**
 * 场地预订锁单 Mapper
 */
@Mapper
public interface CourtBookingLockMapper extends BaseMapper<CourtBookingLock> {
    
    /**
     * 清理过期的订单（将待支付且过期的锁单状态改为已取消）
     * @param currentTime 当前时间
     * @return 更新的记录数
     */
    int clearOutExpiredOrders(@Param("currentTime") Date currentTime);
}
