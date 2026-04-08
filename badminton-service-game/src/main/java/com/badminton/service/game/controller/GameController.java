package com.badminton.service.game.controller;

import com.badminton.common.core.result.Result;
import com.badminton.service.game.domain.dto.GameInviteListQueryDTO;
import com.badminton.service.game.domain.dto.JoinInviteDTO;
import com.badminton.service.game.domain.dto.PublishInviteDTO;
import com.badminton.service.game.service.impl.GameServiceimpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Game控制器 - C端
 */
@RequestMapping("/client/v1/game/invite")
@RestController
@Slf4j
public class GameController {
    @Autowired
    private GameServiceimpl gameService;

    /*
        获取约球列表
        /client/v1/game/invite/list
     */
    @RequestMapping("/list")
    public Result list(@RequestHeader("Authorization") String token,@ModelAttribute GameInviteListQueryDTO gameInviteListQueryDTO) {
        log.info("获取约球列表");
        return Result.success("获取约球列表成功", gameService.list(gameInviteListQueryDTO));
    }

    /*
        约球详情
        /client/v1/game/invite/{inviteId}
     */
    @GetMapping("/{inviteId}")
    public Result detail(@RequestHeader("Authorization") String token, @PathVariable Long inviteId) {
        log.info("获取约球详情");
        return Result.success("获取约球详情成功", gameService.detail(token,inviteId));
    }

    /*
        发布约球
        /client/v1/game/invite/publish
     */
    @PostMapping("/publish")
    public Result publish(@RequestHeader("Authorization") String token, @RequestBody PublishInviteDTO publishInviteDTO) {
        log.info("发布约球");
        return Result.success("发布约球成功", gameService.publish(token,publishInviteDTO));
    }

    /*
        加入约球
        /client/v1/game/invite/join
     */
    @PostMapping("/join")
    public Result join(@RequestHeader("Authorization") String token, @RequestBody JoinInviteDTO joinInviteDTO) {
        log.info("加入约球");
        return Result.success("加入约球成功", gameService.join(token, joinInviteDTO.getInviteId()));
    }
    /*
        取消约球/删除约球
        /client/v1/game/invite/{inviteId}
     */
    @DeleteMapping("/{inviteId}")
    public Result cancel(@RequestHeader("Authorization") String token, @PathVariable Long inviteId) {
        log.info("取消约球");
        return Result.success("取消约球成功", gameService.cancel(token, inviteId));
    }
    /*
        退出约球
        /client/v1/game/invite/quit
     */
    @PostMapping("/quit")
    public Result quit(@RequestHeader("Authorization") String token, @RequestBody JoinInviteDTO joinInviteDTO) {
        log.info("退出约球");
        return Result.success("退出约球成功", gameService.quit(token, joinInviteDTO.getInviteId()));
    }
}
