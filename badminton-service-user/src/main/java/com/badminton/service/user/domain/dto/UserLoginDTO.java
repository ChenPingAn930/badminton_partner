package com.badminton.service.user.domain.dto;

import javax.validation.constraints.NotBlank;

/**
 * 用户登录DTO
 */
public class UserLoginDTO {
    
    @NotBlank(message = "手机号不能为空")
    private Long phone;
    
    private String code;
    
    private String password;
    
    // Getter和Setter方法
    public Long getPhone() {
        return phone;
    }
    
    public void setPhone(Long phone) {
        this.phone = phone;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
}
