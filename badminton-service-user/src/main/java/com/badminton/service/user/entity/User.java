package com.badminton.service.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户表
 */
@Data
@TableName("users")
public class User extends BaseEntity {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String phone;
    
    private String password;
    
    private String nickname;
    
    private String avatarUrl;
    
    private Integer badmintonLevel;

    private String Province;
    
    private String city;
    
    private String cityCode;
    
    private String district;
    
    private String school;
    
    private Integer status;

    private String userKey;

    /**
     * 在线状态：0-离线 1-在线
     */
    @TableField("online_status")
    private Integer onlineStatus;

    /**
     * 最后心跳时间
     */
    @TableField("last_heartbeat_time")
    private LocalDateTime lastHeartbeatTime;
//
////    private LocalDateTime createdAt;
////
////    private LocalDateTime updated_at;
//    // Getter和Setter方法
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public String getNickname() {
//        return nickname;
//    }
//
//    public void setNickname(String nickname) {
//        this.nickname = nickname;
//    }
//
//    public String getAvatarUrl() {
//        return avatarUrl;
//    }
//
//    public void setAvatarUrl(String avatarUrl) {
//        this.avatarUrl = avatarUrl;
//    }
//
//    public Integer getBadmintonLevel() {
//        return badmintonLevel;
//    }
//
//    public void setBadmintonLevel(Integer badmintonLevel) {
//        this.badmintonLevel = badmintonLevel;
//    }
//
//    public String getProvince() {
//        return Province;
//    }
//
//    public void setProvince(String province) {
//        Province = province;
//    }
//
//    public String getCityCode() {
//        return cityCode;
//    }
//
//    public void setCityCode(String cityCode) {
//        this.cityCode = cityCode;
//    }
//
//    public String getCity() {
//        return city;
//    }
//
//    public void setCity(String city) {
//        this.city = city;
//    }
//
//    public String getDistrict() {
//        return district;
//    }
//
//    public void setDistrict(String district) {
//        this.district = district;
//    }
//
//    public String getSchool() {
//        return school;
//    }
//
//    public void setSchool(String school) {
//        this.school = school;
//    }
//
//    public Integer getStatus() {
//        return status;
//    }
//
//    public void setStatus(Integer status) {
//        this.status = status;
//    }
//
//    public String getUserKey() {
//        return userKey;
//    }
//
//    public void setUserKey(String userKey) {
//        this.userKey = userKey;
//    }
    
}
