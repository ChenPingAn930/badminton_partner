package com.badminton.service.court.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 球馆主表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("courts")
public class Court extends BaseEntity {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 名称
     */
    private String name;
    
    /**
     * 封面图片
     */
    private String coverImage;
    
    /**
     * 地址
     */
    private String address;
    
    /**
     * 业务时间
     */
    private String businessHours;
    
    /**
     * 价格
     */
    private BigDecimal pricePerHour;
    
    /**
     * 图片列表
     */
    private String imagesList;
    
    /**
     * 描述
     */
    private String description;
    
    /**
     * 城市
     */
    private String city;
    
    /**
     * 区
     */
    private String district;
    
    /**
     * 城市编码
     */
    @TableField("city_code")
    private String cityCode;
    
    /**
     * 状态
     */
    private Integer status;
}
