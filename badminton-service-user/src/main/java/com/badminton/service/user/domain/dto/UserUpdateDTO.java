package com.badminton.service.user.domain.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 用户更新DTO
 */
@Data
public class UserUpdateDTO {
    
    @NotBlank(message = "昵称不能为空")
    private String nickname;
    
    private String avatarUrl;
    //城市编码
    private String cityCode;
    // 学校
    private String school;
    // 羽毛球等级
    private Integer badmintonLevel;
}