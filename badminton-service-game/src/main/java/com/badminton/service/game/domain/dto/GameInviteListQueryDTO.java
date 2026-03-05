package com.badminton.service.game.domain.dto;


import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 约球列表查询DTO
 */
public class GameInviteListQueryDTO {
    // 开始日期
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate StartDate;
    // 结束日期
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate EndDate;
    // 最低等级要求
    private Integer minLevel;
    // 城市编号
    private String city;
    // 页码
    private Integer pageNum;
    // 每页大小
    private Integer pageSize;
    
    // Getter和Setter方法

    public LocalDate getStartDate() {
        return StartDate;
    }

    public void setStartDate(LocalDate startDate) {
        StartDate = startDate;
    }

    public LocalDate getEndDate() {
        return EndDate;
    }

    public void setEndDate(LocalDate endDate) {
        EndDate = endDate;
    }
    
    public Integer getMinLevel() {
        return minLevel;
    }
    
    public void setMinLevel(Integer minLevel) {
        this.minLevel = minLevel;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public Integer getPageNum() {
        return pageNum;
    }
    
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    
}
