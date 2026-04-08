package com.badminton.service.court.controller;

import com.badminton.common.core.result.Result;
import com.badminton.service.court.domain.dto.CourtQueryDTO;
import com.badminton.service.court.domain.vo.CourtBookingVO;
import com.badminton.service.court.domain.vo.CourtVO;
import com.badminton.service.court.service.CourtService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 球馆控制器 - C 端
 */
@RequestMapping("/client/v1/court")
@RestController
@Slf4j
public class CourtController {
    
    @Autowired
    private CourtService courtService;
    
    /**
     * 获取球馆列表
     * /client/v1/court/list
     */
    @RequestMapping("/list")
    public Result list(@RequestHeader("Authorization") String token, 
                      @ModelAttribute CourtQueryDTO courtQueryDTO) {
        log.info("获取球馆列表");
        return Result.success("获取球馆列表成功", courtService.list(courtQueryDTO));
    }

    /**
     * 获取球馆详情
     * /client/v1/court/detail
     */
    @RequestMapping("/{courtId}")
    public Result detail(@RequestHeader("Authorization") String token,
                        @PathVariable Long courtId) {
        log.info("获取球馆详情，球馆 ID: {}", courtId);
        CourtVO courtVO = courtService.detail(courtId);
        if (courtVO == null) {
            return Result.error("球馆不存在");
        }
        return Result.success("获取球馆详情成功", courtVO);
    }
    /**
     * 获取场地列表
     * /client/v1/court/{courtId}/availability
     */
    @GetMapping("/{courtId}/availability")
    public Result availability(@RequestHeader("Authorization") String token,
                               @PathVariable Long courtId,
                               @RequestParam("bookingDate") String date) {
        log.info("获取场地列表");
        CourtBookingVO courtBookingVO = courtService.availability(token,courtId, date);
        return Result.success("获取场地列表成功", courtBookingVO);
    }
}
