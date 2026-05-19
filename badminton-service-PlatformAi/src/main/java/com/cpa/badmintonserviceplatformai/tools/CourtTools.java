package com.cpa.badmintonserviceplatformai.tools;

import com.badminton.common.core.dto.CourtCourtDTO;
import com.badminton.common.core.dto.CourtDTO;
import com.badminton.common.core.util.CityCodeUtil;
import com.cpa.badmintonserviceplatformai.feign.CourtFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 球馆相关工具类
 * 提供给AI调用的工具方法，用于查询球馆和场地信息
 */
@Slf4j
@Component
public class CourtTools {
    
    @Autowired
    private CourtFeignClient courtFeignClient;

    @Autowired
    private CityCodeUtil cityCodeUtil;
    
    /**
     * 搜索球馆
     *
     * @param name 球馆名称（可选，模糊查询）
     * @param cityName 城市或区县名称（可选，后端会自动转换为城市编号）
     * @return 球馆列表的JSON字符串
     */
    @Tool(description = "根据球馆名称或城市搜索球馆信息。如果只传名称则按名称搜索，如果只传城市则按城市搜索，同时传入则取交集。")
    public String searchCourts(String name, String cityName) {
        try {
            log.info("AI工具调用：搜索球馆，name={}, cityName={}", name, cityName);

            // 参数校验
            if ((name == null || name.trim().isEmpty()) && (cityName == null || cityName.trim().isEmpty())) {
                return "{\"error\": \"请至少提供球馆名称或城市名称\"}";
            }

            String cityCode = null;
            if (cityName != null && !cityName.trim().isEmpty()) {
                cityCode = cityCodeUtil.getCityCodeByName(cityName);
                if (cityCode == null) {
                    return "{\"message\": \"未找到城市 '" + cityName + "' 对应的编码，请尝试其他城市名称\"}";
                }
            }

            List<CourtDTO> courts = courtFeignClient.searchCourts(
                    (name != null && !name.trim().isEmpty()) ? name : null,
                    cityCode
            );

            if (courts == null || courts.isEmpty()) {
                return "{\"message\": \"未找到相关球馆\"}";
            }

            // 简化返回数据
            List<Map<String, Object>> result = courts.stream().map(court -> {
                Map<String, Object> info = new HashMap<>();
                info.put("id", court.getId());
                info.put("name", court.getName());
                info.put("address", court.getAddress());
                info.put("city", court.getCity());
                info.put("district", court.getDistrict());
                info.put("pricePerHour", court.getPricePerHour());
                info.put("businessHours", court.getBusinessHours());
                return info;
            }).collect(Collectors.toList());

            return result.toString();
        } catch (Exception e) {
            log.error("搜索球馆失败", e);
            return "{\"error\": \"查询失败: " + e.getMessage() + "\"}";
        }
    }
    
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
