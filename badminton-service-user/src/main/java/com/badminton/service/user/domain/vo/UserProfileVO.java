package com.badminton.service.user.domain.vo;

import java.math.BigDecimal;

/**
 * 用户扩展信息VO（含战绩）
 */
public class UserProfileVO {
    
    private String nickname;
    
    private String avatarUrl;
    
    private Integer badmintonLevel;
    
    private String province;
    
    private String city;
    
    private String district;
    
    private String cityCode;
    
    private String school;
    
//    private Integer status;

    // 战绩功能展示不开发
//    private Integer totalMatches;
//
//    private Integer winCount;
//
//    private BigDecimal winRate;
    
    // Getter和Setter方法
    
    public String getNickname() {
        return nickname;
    }
    
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    
    public String getAvatarUrl() {
        return avatarUrl;
    }
    
    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
    
    public Integer getBadmintonLevel() {
        return badmintonLevel;
    }
    
    public void setBadmintonLevel(Integer badmintonLevel) {
        this.badmintonLevel = badmintonLevel;
    }
    
    public String getProvince() {
        return province;
    }
    
    public void setProvince(String province) {
        this.province = province;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getDistrict() {
        return district;
    }
    
    public void setDistrict(String district) {
        this.district = district;
    }
    
    public String getCityCode() {
        return cityCode;
    }
    
    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }
    
    public String getSchool() {
        return school;
    }
    
    public void setSchool(String school) {
        this.school = school;
    }
    
//    public Integer getStatus() {
//        return status;
//    }
//
//    public void setStatus(Integer status) {
//        this.status = status;
//    }
    
//    public Integer getTotalMatches() {
//        return totalMatches;
//    }
//
//    public void setTotalMatches(Integer totalMatches) {
//        this.totalMatches = totalMatches;
//    }
//
//    public Integer getWinCount() {
//        return winCount;
//    }
//
//    public void setWinCount(Integer winCount) {
//        this.winCount = winCount;
//    }
//
//    public BigDecimal getWinRate() {
//        return winRate;
//    }
//
//    public void setWinRate(BigDecimal winRate) {
//        this.winRate = winRate;
//    }
    
}
