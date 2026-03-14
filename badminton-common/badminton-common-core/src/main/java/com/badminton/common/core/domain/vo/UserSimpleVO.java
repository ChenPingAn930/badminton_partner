package com.badminton.common.core.domain.vo;

import lombok.Data;

@Data
public class UserSimpleVO {
    //private Long userId;
    private String nickname;
    private String avatarUrl;
    private Integer badmintonLevel;
}
