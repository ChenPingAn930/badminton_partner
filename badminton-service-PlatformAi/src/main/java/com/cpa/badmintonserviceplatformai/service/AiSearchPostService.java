package com.cpa.badmintonserviceplatformai.service;

import com.cpa.badmintonserviceplatformai.domain.vo.AiSearchPostResponseVO;

/**
 * AI搜索帖子服务接口
 */
public interface AiSearchPostService {

    /**
     * 使用自然语言搜索帖子
     * 
     * @param query 自然语言查询语句
     * @return 搜索结果
     */
    AiSearchPostResponseVO searchPosts(String query);
}
