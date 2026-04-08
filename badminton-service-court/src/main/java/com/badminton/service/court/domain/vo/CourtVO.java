package com.badminton.service.court.domain.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 球馆 VO
 */
@Data
public class CourtVO {
    
    /**
     * 球馆 ID
     */
    private Long id;
    
    /**
     * 球馆名称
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
     * 每小时价格
     */
    private BigDecimal pricePerHour;
    
    /**
     * 城市
     */
    private String city;
    
    /**
     * 区/县
     */
    private String district;
    
    /**
     * 城市编码（JSON 输出为 cityCode）
     */
    @JsonProperty("cityCode")
    private String cityCode;
    
    /**
     * 状态（1:营业中 0:已关闭）
     */
    private Integer status;
    
    /**
     * 营业时间（JSON 格式：{"start": "09:00", "end": "22:00"}）
     */
    private String businessHours;
    
    /**
     * 图片列表（JSON 数组格式）
     */
    private String imagesList;
    
    /**
     * 描述
     */
    private String description;
}
