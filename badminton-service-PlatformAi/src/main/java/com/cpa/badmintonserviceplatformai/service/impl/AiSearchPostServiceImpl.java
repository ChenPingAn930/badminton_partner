package com.cpa.badmintonserviceplatformai.service.impl;

import com.cpa.badmintonserviceplatformai.domain.vo.AiSearchPostResponseVO;
import com.cpa.badmintonserviceplatformai.service.AiSearchPostService;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * AI搜索帖子服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AiSearchPostServiceImpl implements AiSearchPostService {

    // 设计意图：为搜索任务创建一个专用的 ChatClient，配置特定的系统提示词和工具集
    private final ChatClient AIsearchClient;

    @Override
    public AiSearchPostResponseVO searchPosts(String query) {
        log.info("开始AI搜索帖子，query={}", query);
        
        // 核心逻辑：依赖强化的系统提示词，强制 AI 调用 searchGames 工具
        String toolResult = AIsearchClient.prompt()
                .user(u -> u.text("请搜索：{query}").param("query", query))
                .call()
                .content();
        
        log.info("AI工具调用返回结果：{}", toolResult);
        
        // 解析并封装 VO
        AiSearchPostResponseVO responseVO = new AiSearchPostResponseVO();
        responseVO.setPageNum(1);
        responseVO.setPageSize(10);
        
        try {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            
            // 关键修复：如果 AI 返回的是带引号的字符串（如 "{...}"），需要先解析成 String
            JsonNode rootNode = mapper.readTree(toolResult);
            if (rootNode.isTextual()) {
                // 去掉外层引号，重新解析内部的 JSON 对象
                String innerJson = rootNode.asText();
                rootNode = mapper.readTree(innerJson);
            }
            
            if (rootNode.has("total")) {
                responseVO.setTotal(rootNode.get("total").asLong());
            }
            if (rootNode.has("games") && rootNode.get("games").isArray()) {
                List<AiSearchPostResponseVO.PostInfoVO> records = mapper.convertValue(
                        rootNode.get("games"), 
                        new com.fasterxml.jackson.core.type.TypeReference<List<AiSearchPostResponseVO.PostInfoVO>>() {}
                );
                responseVO.setRecords(records);
            }
        } catch (Exception e) {
            log.error("解析 AI 搜索结果失败", e);
            responseVO.setTotal(0L);
            responseVO.setRecords(new java.util.ArrayList<>());
        }
        
        return responseVO;
    }
}
