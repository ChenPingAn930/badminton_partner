package com.badminton.service.court.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.badminton.common.database.entity.BaseEntity;

/**
 * 场地编号表
 */
@TableName("court_courts")
public class CourtCourt extends BaseEntity {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long courtId;
    
    private String courtNumber;
    
    private Integer status;
    
    // Getter和Setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getCourtId() {
        return courtId;
    }
    
    public void setCourtId(Long courtId) {
        this.courtId = courtId;
    }
    
    public String getCourtNumber() {
        return courtNumber;
    }
    
    public void setCourtNumber(String courtNumber) {
        this.courtNumber = courtNumber;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
}
