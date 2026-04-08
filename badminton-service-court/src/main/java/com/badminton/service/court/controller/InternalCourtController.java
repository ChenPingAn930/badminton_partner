package com.badminton.service.court.controller;

import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import com.badminton.common.database.entity.Court;
import com.badminton.common.database.entity.CourtCourt;
import com.badminton.common.database.mapper.CourtCourtMapper;
import com.badminton.common.database.mapper.CourtMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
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
}
