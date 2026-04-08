package com.badminton.common.core.dto;

import lombok.Data;
import java.io.Serializable;

/**
 * 用户信息 DTO - 用于 Feign 跨服务调用
 * 
 * 架构说明:
 * - 微服务间通过 DTO 传输数据,避免直接共享实体类
 * - 不包含敏感字段(如 password)
 * - 实现 Serializable 接口以支持网络传输
 * 
 * 使用场景:
 * - Feign Client 远程调用返回的用户信息
 * - 跨服务传递用户基础数据
 */
@Data
public class UserDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 用户ID
     */
    private Long id;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 昵称
     */
    private String nickname;
    
    /**
     * 头像URL
     */
    private String avatarUrl;
    
    /**
     * 中羽等级
     */
    private Integer badmintonLevel;
    
    /**
     * 省份
     */
    private String Province;
    
    /**
     * 城市
     */
    private String city;
    
    /**
     * 城市编码
     */
    private String cityCode;
    
    /**
     * 区县
     */
    private String district;
    
    /**
     * 学校
     */
    private String school;
    
    /**
     * 状态
     */
    private Integer status;
    
    /**
     * 用户唯一标识
     */
    private String userKey;
    
    /**
     * 在线状态：0-离线 1-在线
     */
    private Integer onlineStatus;
}
