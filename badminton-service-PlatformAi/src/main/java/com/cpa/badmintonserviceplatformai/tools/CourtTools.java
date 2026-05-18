package com.cpa.badmintonserviceplatformai.tools;

import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import com.cpa.badmintonserviceplatformai.feign.CourtFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 球馆相关工具类
 * 提供给AI调用的工具方法，用于查询球馆和场地信息
 */
@Slf4j
@Component
public class CourtTools {
    
    @Autowired
    private CourtFeignClient courtFeignClient;
    
    /**
     * 查询球馆详情
     * 
     * @param courtId 球馆ID
     * @return 球馆信息的JSON字符串
     */
    @Tool(description = "根据球馆ID查询球馆的详细信息，包括名称、地址、设施等")
    public String searchCourtDetail(Long courtId) {
        try {
            log.info("AI工具调用：查询球馆详情，courtId={}", courtId);
            
            CourtDTO court = courtFeignClient.getCourtById(courtId);
            
            if (court == null) {
                return "{\"error\": \"球馆不存在\"}";
            }
            
            // 构建简化的球馆信息
            Map<String, Object> courtInfo = new HashMap<>();
            courtInfo.put("id", court.getId());
            courtInfo.put("name", court.getName());
            courtInfo.put("address", court.getAddress());
            courtInfo.put("businessHours", court.getBusinessHours());
            courtInfo.put("pricePerHour", court.getPricePerHour());
            courtInfo.put("description", court.getDescription());
            courtInfo.put("city", court.getCity());
            courtInfo.put("district", court.getDistrict());
            
            return courtInfo.toString();
        } catch (Exception e) {
            log.error("查询球馆详情失败", e);
            return "{\"error\": \"查询失败: " + e.getMessage() + "\"}";
        }
    }
    
    /**
     * 查询场地详情
     * 
     * @param courtCourtId 场地ID
     * @return 场地信息的JSON字符串
     */
    @Tool(description = "根据场地ID查询场地的详细信息，包括场地编号、类型、价格等")
    public String searchCourtCourtDetail(Long courtCourtId) {
        try {
            log.info("AI工具调用：查询场地详情，courtCourtId={}", courtCourtId);
            
            CourtCourtDTO courtCourt = courtFeignClient.getCourtCourtById(courtCourtId);
            
            if (courtCourt == null) {
                return "{\"error\": \"场地不存在\"}";
            }
            
            // 构建简化的场地信息
            Map<String, Object> courtCourtInfo = new HashMap<>();
            courtCourtInfo.put("id", courtCourt.getId());
            courtCourtInfo.put("courtId", courtCourt.getCourtId());
            courtCourtInfo.put("courtNumber", courtCourt.getCourtNumber());
            courtCourtInfo.put("status", courtCourt.getStatus());
            
            return courtCourtInfo.toString();
        } catch (Exception e) {
            log.error("查询场地详情失败", e);
            return "{\"error\": \"查询失败: " + e.getMessage() + "\"}";
        }
    }
}
