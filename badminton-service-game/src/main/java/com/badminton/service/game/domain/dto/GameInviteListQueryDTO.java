package com.badminton.service.game.domain.dto;


import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@Data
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
}
