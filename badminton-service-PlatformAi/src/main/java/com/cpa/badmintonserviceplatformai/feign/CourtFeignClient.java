package com.cpa.badmintonserviceplatformai.feign;

import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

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

    /**
     * 搜索球馆（支持名称模糊查询和城市编号筛选）
     *
     * @param name 球馆名称（可选，模糊匹配）
     * @param cityCode 城市编号（可选，精确匹配）
     * @return 球馆列表
     */
    @GetMapping("/search")
    List<CourtDTO> searchCourts(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "cityCode", required = false) String cityCode);
}
