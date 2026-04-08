package com.badminton.common.core.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 场馆 DTO
 * 用于服务间调用，避免直接依赖 Entity
 */
@Data
public class CourtDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 场馆ID
     */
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
     * 价格（每小时）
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
    private String cityCode;
    
    /**
     * 状态
     */
    private Integer status;
}
