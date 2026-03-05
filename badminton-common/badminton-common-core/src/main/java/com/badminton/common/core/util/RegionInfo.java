package com.badminton.common.core.util;

/**
 * 行政区划信息
 * 用于处理省市区三级行政单位查询
 */
public class RegionInfo {
    
    /**
     * 省级行政单位
     * 例如：重庆市、四川省
     */
    private String province;
    
    /**
     * 市级行政单位
     * 例如：重庆市、成都市
     */
    private String city;
    
    /**
     * 区级行政单位
     * 例如：涪陵区、武侯区
     */
    private String district;
    
    /**
     * 无参构造函数
     */
    public RegionInfo() {
    }
    
    /**
     * 带参构造函数
     * 
     * @param province 省级行政单位
     * @param city 市级行政单位
     * @param district 区级行政单位
     */
    public RegionInfo(String province, String city, String district) {
        this.province = province;
        this.city = city;
        this.district = district;
    }
    
    /**
     * 获取省级行政单位
     * 
     * @return 省级行政单位
     */
    public String getProvince() {
        return province;
    }
    
    /**
     * 设置省级行政单位
     * 
     * @param province 省级行政单位
     */
    public void setProvince(String province) {
        this.province = province;
    }
    
    /**
     * 获取市级行政单位
     * 
     * @return 市级行政单位
     */
    public String getCity() {
        return city;
    }
    
    /**
     * 设置市级行政单位
     * 
     * @param city 市级行政单位
     */
    public void setCity(String city) {
        this.city = city;
    }
    
    /**
     * 获取区级行政单位
     * 
     * @return 区级行政单位
     */
    public String getDistrict() {
        return district;
    }
    
    /**
     * 设置区级行政单位
     * 
     * @param district 区级行政单位
     */
    public void setDistrict(String district) {
        this.district = district;
    }
    
}
