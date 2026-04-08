package com.badminton.common.database.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 场地预订锁单表
 */
@Data
@TableName("court_booking_locks")
public class CourtBookingLock {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 场地 ID
     */
    private Long courtCourtId;
    
    /**
     * 球馆 ID
     */
    private Long courtId;
    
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
     * 订单号
     */
    private String orderNo;
    
    /**
     * 订单总价
     */
    private BigDecimal totalPrice;
    
    /**
     * 锁定时间
     */
    private Date lockTime;
    
    /**
     * 过期时间
     */
    private Date expireTime;
    
    /**
     * 状态（0:待支付，1:已支付，2:已取消/过期）
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdAt;
}
