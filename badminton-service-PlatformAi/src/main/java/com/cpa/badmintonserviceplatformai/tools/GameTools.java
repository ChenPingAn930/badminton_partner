package com.cpa.badmintonserviceplatformai.tools;

import com.badminton.common.core.dto.GameInfoDTO;
import com.badminton.common.core.dto.GameQueryDTO;
import com.badminton.common.core.dto.PublishGameDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.result.Result;
import com.cpa.badmintonserviceplatformai.feign.GameFeignClient;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 约球相关工具类
 * 提供给AI调用的工具方法，用于查询和发布约球
 */
@Slf4j
@Component
public class GameTools {
    
    @Autowired
    private GameFeignClient gameFeignClient;
    
    /**
     * 查询约球列表
     * 
     * @param cityCode 城市编号（可选）
     * @param gameDate 日期，格式yyyy-MM-dd（可选）
     * @param minLevel 最低等级要求（可选）
     * @param maxLevel 最高等级要求（可选）
     * @return 约球列表的JSON字符串
     */
    @Tool(description = "查询约球活动列表，可以根据城市、日期、等级等条件筛选")
    public String searchGames(String cityCode, String gameDate, Integer minLevel, Integer maxLevel) {
        try {
            log.info("AI工具调用：查询约球列表，cityCode={}, gameDate={}, minLevel={}, maxLevel={}", 
                    cityCode, gameDate, minLevel, maxLevel);
            
            // 构建查询条件
            GameQueryDTO queryDTO = new GameQueryDTO();
            queryDTO.setCityCode(cityCode);
            queryDTO.setGameDate(gameDate);
            queryDTO.setMinLevel(minLevel);
            queryDTO.setMaxLevel(maxLevel);
            queryDTO.setPageNum(1);
            queryDTO.setPageSize(10);
            
            Result<PageResult<GameInfoDTO>> result = gameFeignClient.list(queryDTO);
            
            if (result == null || result.getData() == null) {
                return "{\"error\": \"查询失败\"}";
            }
            
            PageResult<GameInfoDTO> pageResult = result.getData();
            List<GameInfoDTO> games = pageResult.getRecords();
            
            // 简化返回数据，只保留关键信息
            List<Map<String, Object>> simplifiedGames = games.stream().map(game -> {
                Map<String, Object> gameInfo = new HashMap<>();
                gameInfo.put("id", game.getId());
                gameInfo.put("title", game.getTitle());
                gameInfo.put("gameDate", game.getGameDate());
                gameInfo.put("startTime", game.getStartTime());
                gameInfo.put("endTime", game.getEndTime());
                gameInfo.put("courtName", game.getCourtName());
                gameInfo.put("currentParticipants", game.getCurrentParticipants());
                gameInfo.put("maxParticipants", game.getMaxParticipants());
                gameInfo.put("minLevel", game.getMinLevel());
                gameInfo.put("maxLevel", game.getMaxLevel());
                gameInfo.put("publisherNickname", game.getPublisherNickname());
                return gameInfo;
            }).collect(Collectors.toList());
            
            Map<String, Object> response = new HashMap<>();
            response.put("total", pageResult.getTotal());
            response.put("games", simplifiedGames);
            
            // 使用 ObjectMapper 将对象转换为标准的 JSON 字符串
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(response);
        } catch (Exception e) {
            log.error("查询约球列表失败", e);
            return "{\"error\": \"查询失败: " + e.getMessage() + "\"}";
        }
    }
    
    /**
     * 查询约球详情
     * 
     * @param inviteId 约球ID
     * @return 约球详情的JSON字符串
     */
    @Tool(description = "根据约球ID查询约球的详细信息")
    public String searchGameDetail(Long inviteId) {
        try {
            log.info("AI工具调用：查询约球详情，inviteId={}", inviteId);
            
            Result<GameInfoDTO> result = gameFeignClient.detail(inviteId);
            
            if (result == null || result.getData() == null) {
                return "{\"error\": \"约球不存在\"}";
            }
            
            GameInfoDTO game = result.getData();
            
            // 构建简化的约球信息
            Map<String, Object> gameInfo = new HashMap<>();
            gameInfo.put("id", game.getId());
            gameInfo.put("title", game.getTitle());
            gameInfo.put("content", game.getContent());
            gameInfo.put("gameDate", game.getGameDate());
            gameInfo.put("startTime", game.getStartTime());
            gameInfo.put("endTime", game.getEndTime());
            gameInfo.put("courtName", game.getCourtName());
            gameInfo.put("currentParticipants", game.getCurrentParticipants());
            gameInfo.put("maxParticipants", game.getMaxParticipants());
            gameInfo.put("minLevel", game.getMinLevel());
            gameInfo.put("maxLevel", game.getMaxLevel());
            gameInfo.put("publisherNickname", game.getPublisherNickname());
            gameInfo.put("publisherLevel", game.getPublisherLevel());
            
            return gameInfo.toString();
        } catch (Exception e) {
            log.error("查询约球详情失败", e);
            return "{\"error\": \"查询失败: " + e.getMessage() + "\"}";
        }
    }
    
    /**
     * 发布约球
     * 
     * @param title 标题
     * @param content 内容描述
     * @param gameDate 日期，格式yyyy-MM-dd
     * @param startTime 开始时间，格式HH:mm
     * @param endTime 结束时间，格式HH:mm
     * @param courtId 球馆ID（可选）
     * @param minLevel 最低等级要求（可选）
     * @param maxLevel 最高等级要求（可选）
     * @param maxParticipants 最大人数
     * @return 发布结果的JSON字符串
     */
    @Tool(description = "发布新的约球活动，需要提供标题、时间、地点等信息")
    public String publishGame(String title, String content, String gameDate, 
                              String startTime, String endTime, Long courtId,
                              Integer minLevel, Integer maxLevel, Integer maxParticipants) {
        try {
            log.info("AI工具调用：发布约球，title={}", title);
            
            // 注意：用户认证由网关处理，这里直接调用Feign接口
            // 用户信息通过请求头传递给game-service，game-service从UserContext获取
            
            // 构建发布信息
            PublishGameDTO publishDTO = new PublishGameDTO();
            publishDTO.setTitle(title);
            publishDTO.setContent(content);
            publishDTO.setGameDate(gameDate);
            publishDTO.setStartTime(startTime);
            publishDTO.setEndTime(endTime);
            publishDTO.setCourtId(courtId != null ? courtId : 0L);
            publishDTO.setMinLevel(minLevel != null ? minLevel : 1);
            publishDTO.setMaxLevel(maxLevel != null ? maxLevel : 15);
            publishDTO.setMaxParticipants(maxParticipants != null ? maxParticipants : 4);
            
            Result<Integer> result = gameFeignClient.publish(publishDTO);
            
            if (result != null && result.getCode() == 200) {
                return "{\"success\": true, \"message\": \"约球发布成功\"}";
            } else {
                return "{\"error\": \"发布失败: " + (result != null ? result.getMessage() : "未知错误") + "\"}";
            }
        } catch (Exception e) {
            log.error("发布约球失败", e);
            return "{\"error\": \"发布失败: " + e.getMessage() + "\"}";
        }
    }
}
