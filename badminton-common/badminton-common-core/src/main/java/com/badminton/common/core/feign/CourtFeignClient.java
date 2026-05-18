package com.badminton.common.core.feign;

import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 场馆服务 Feign 客户端
 * 使用示例：
 * @Autowired
 * private CourtFeignClient courtFeignClient;
 * 
 * CourtDTO court = courtFeignClient.getCourtById(courtId);
 */
@FeignClient(name = "court-service", path = "/internal/court", contextId = "courtFeignClient")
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
     * 清除场地可用性缓存
     * 
     * @param courtId 球馆ID
     * @param date 日期
     */
    @PostMapping("/cache/availability/clear")
    void clearAvailabilityCache(
        @RequestParam("courtId") Long courtId,
        @RequestParam("date") String date
    );
}
