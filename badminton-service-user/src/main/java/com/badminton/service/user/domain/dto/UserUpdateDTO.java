package com.badminton.service.user.domain.dto;

import javax.validation.constraints.NotBlank;

/**
 * 用户更新DTO
 */
public class UserUpdateDTO {
    
    @NotBlank(message = "昵称不能为空")
    private String nickname;
    
    private String avatarUrl;
    
    private String city;
    
    private String district;
    
    private String school;
    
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
    
    public String getSchool() {
        return school;
    }
    
    public void setSchool(String school) {
        this.school = school;
    }
    
}