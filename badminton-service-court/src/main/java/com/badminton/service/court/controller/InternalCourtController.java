package com.badminton.service.court.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import com.badminton.service.court.entity.Court;
import com.badminton.service.court.entity.CourtCourt;
import com.badminton.service.court.mapper.CourtCourtMapper;
import com.badminton.service.court.mapper.CourtMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 场馆内部服务接口
 * 供其他微服务通过 Feign 调用
 */
@Slf4j
@RestController
@RequestMapping("/internal/court")
public class InternalCourtController {
    
    @Autowired
    private CourtMapper courtMapper;
    
    @Autowired
    private CourtCourtMapper courtCourtMapper;
    
    /**
     * 根据场馆ID查询场馆信息
     * 
     * @param courtId 场馆ID
     * @return 场馆DTO
     */
    @GetMapping("/by-id/{courtId}")
    public CourtDTO getCourtById(@PathVariable("courtId") Long courtId) {
        log.info("Feign调用：查询场馆信息，courtId={}", courtId);
        
        Court court = courtMapper.selectById(courtId);
        if (court == null) {
            log.warn("场馆不存在，courtId={}", courtId);
            return null;
        }
        
        CourtDTO courtDTO = new CourtDTO();
        BeanUtils.copyProperties(court, courtDTO);
        
        return courtDTO;
    }
    
    /**
     * 根据场地ID查询场地信息
     * 
     * @param courtCourtId 场地ID
     * @return 场地DTO
     */
    @GetMapping("/court-court/by-id/{courtCourtId}")
    public CourtCourtDTO getCourtCourtById(@PathVariable("courtCourtId") Long courtCourtId) {
        log.info("Feign调用：查询场地信息，courtCourtId={}", courtCourtId);
        
        CourtCourt courtCourt = courtCourtMapper.selectById(courtCourtId);
        if (courtCourt == null) {
            log.warn("场地不存在，courtCourtId={}", courtCourtId);
            return null;
        }
        
        CourtCourtDTO courtCourtDTO = new CourtCourtDTO();
        BeanUtils.copyProperties(courtCourt, courtCourtDTO);
        
        return courtCourtDTO;
    }
    
    /**
     * 搜索球馆（支持名称模糊查询和城市编号筛选）
     * 
     * @param name 球馆名称（可选，模糊匹配）
     * @param cityCode 城市编号（可选，精确匹配）
     * @return 球馆列表
     */
    @GetMapping("/search")
    public java.util.List<CourtDTO> searchCourts(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "cityCode", required = false) String cityCode) {
        log.info("Feign调用：搜索球馆，name={}, cityCode={}", name, cityCode);
        
        LambdaQueryWrapper<Court> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.trim().isEmpty()) {
            wrapper.like(Court::getName, name);
        }
        if (cityCode != null && !cityCode.trim().isEmpty()) {
            wrapper.eq(Court::getCityCode, cityCode);
        }
        
        // 如果两个参数都为空，返回空列表
        if ((name == null || name.trim().isEmpty()) && (cityCode == null || cityCode.trim().isEmpty())) {
            return java.util.Collections.emptyList();
        }
        
        wrapper.eq(Court::getStatus, 1); // 只查询正常状态的球馆
        
        java.util.List<Court> courts = courtMapper.selectList(wrapper);
        return courts.stream().map(court -> {
            CourtDTO dto = new CourtDTO();
            BeanUtils.copyProperties(court, dto);
            return dto;
        }).collect(java.util.stream.Collectors.toList());
    }
    
    /**
     * 清除场地可用性缓存（供 Order 服务调用）
     * 
     * @param courtId 球馆ID
     * @param date 日期
     */
    @PostMapping("/cache/availability/clear")
    @CacheEvict(cacheNames = "court:availability", key = "'court:' + #courtId + ':date:' + #date")
    public void clearAvailabilityCache(
        @RequestParam("courtId") Long courtId,
        @RequestParam("date") String date
    ) {
        log.info("清除场地可用性缓存，courtId={}, date={}", courtId, date);
    }
}
