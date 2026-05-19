package com.cpa.badmintonserviceplatformai.domain.dto;

import lombok.Data;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/**
 * AI搜索帖子请求DTO
 */
@Data
public class AiSearchPostRequestDTO {
    
    /**
     * 自然语言查询语句
     * 例如："明天下午朝阳区适合新手的局"
     */
    private String query;
    
    /**
     * 页码，默认为1
     */
    private Integer pageNum = 1;
    
    /**
     * 每页数量，默认为10，最大为50
     */
    private Integer pageSize = 10;
}
