package com.badminton.service.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 场地预约表（订单的已支付状态）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("court_bookings")
public class CourtBooking extends BaseEntity {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 场地 ID
     */
    private Long courtCourtId;
    
    /**
     * 预约日期
     */
    private String bookingDate;
    
    /**
     * 开始时间
     */
    private String startTime;
    
    /**
     * 结束时间
     */
    private String endTime;
    
    /**
     * 用户 ID
     */
    private Long userId;
    
    /**
     * 状态（0:空闲 1:已预订 2:维修中 3:不可用）
     */
    private Integer status;

    /**
     * 总价
     */
    private BigDecimal totalPrice;

    /**
     * 订单号
     */
    private String orderNo;
}
