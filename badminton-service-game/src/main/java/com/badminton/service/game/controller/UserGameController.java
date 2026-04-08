package com.badminton.service.game.controller;

import com.badminton.common.core.result.Result;
import com.badminton.service.game.domain.dto.MyJoinedGamesQueryDTO;
import com.badminton.service.game.domain.dto.MyPublishedGamesQueryDTO;
import com.badminton.service.game.service.impl.UserGameQueryServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户约球控制器 - C 端
 * 负责处理"我的约球"相关接口
 */
@RequestMapping("/client/v1/my/game")
@RestController
@Slf4j
public class UserGameController {
    
    @Autowired
    private UserGameQueryServiceImpl userGameQueryService;
    
    /**
     * 我发布的约球
     * GET /client/v1/my/game/published
     */
    @GetMapping("/published")
    public Result myPublishedGames(@RequestHeader("Authorization") String token,
                                   @ModelAttribute MyPublishedGamesQueryDTO queryDTO) {
        log.info("获取我发布的约球列表");
        return Result.success("获取我发布的约球列表成功", 
                             userGameQueryService.findMyPublishedGames(token, queryDTO));
    }

    /**
     * 我加入的约球
     * GET /client/v1/my/game/joined
     */
    @GetMapping("/joined")
    public Result myJoinedGames(@RequestHeader("Authorization") String token,
                                @ModelAttribute MyJoinedGamesQueryDTO queryDTO) {
        log.info("获取我加入的约球列表");
        return Result.success("获取我加入的约球列表成功", 
                             userGameQueryService.findMyJoinedGames(token, queryDTO));
    }
}
