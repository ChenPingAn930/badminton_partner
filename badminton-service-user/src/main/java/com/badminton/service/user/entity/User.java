package com.badminton.service.user.entity;

import com.badminton.common.database.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 用户表
 */
@Data
@EqualsAndHashCode(callSuper = true)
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
    
}
