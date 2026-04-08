package com.badminton.service.game.service;

import com.badminton.common.core.result.PageResult;
import com.badminton.service.game.domain.dto.MyJoinedGamesQueryDTO;
import com.badminton.service.game.domain.dto.MyPublishedGamesQueryDTO;
import com.badminton.service.game.domain.vo.GameInviteVO;

/**
 * 用户约球查询服务
 * 负责处理"我的约球"相关查询业务
 */
public interface UserGameQueryService {
    
    /**
     * 查询我发布的约球列表
     *
     * @param token 用户 token
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    PageResult<GameInviteVO> findMyPublishedGames(String token, MyPublishedGamesQueryDTO queryDTO);
    
    /**
     * 查询我加入的约球列表
     *
     * @param token 用户 token
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    PageResult<GameInviteVO> findMyJoinedGames(String token, MyJoinedGamesQueryDTO queryDTO);
}
