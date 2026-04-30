package com.badminton.service.court.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 场地编号表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("court_courts")
public class CourtCourt extends BaseEntity {
    
    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 球馆 ID
     */
    private Long courtId;
    
    /**
     * 场地编号
     */
    private String courtNumber;
    
    /**
     * 状态
     */
    private Integer status;
}
