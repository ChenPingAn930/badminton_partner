package com.cpa.badmintonserviceplatformai.feign;

import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 场馆服务 Feign 客户端（Spring Boot 3.x 版本）
 * 用于AI工具调用，查询球馆和场地信息
 */
@FeignClient(name = "court-service", path = "/internal/court", contextId = "aiCourtFeignClient")
public interface CourtFeignClient {
    
    /**
     * 根据场馆ID查询场馆信息
     * 
     * @param courtId 场馆ID
     * @return 场馆DTO
     */
    @GetMapping("/by-id/{courtId}")
    CourtDTO getCourtById(@PathVariable("courtId") Long courtId);
    
    /**
     * 根据场地ID查询场地信息
     * 
     * @param courtCourtId 场地ID
     * @return 场地DTO
     */
    @GetMapping("/court-court/by-id/{courtCourtId}")
    CourtCourtDTO getCourtCourtById(@PathVariable("courtCourtId") Long courtCourtId);
}
