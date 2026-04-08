package com.badminton.service.game.controller;

import com.badminton.common.core.domain.dto.QueryDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.result.Result;
import com.badminton.service.game.domain.dto.PublishCommentDTO;
import com.badminton.service.game.domain.vo.GameCommentVo;
import com.badminton.service.game.service.GameCommentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("/client/v1/game/comment")
public class GameCommentController {
    @Autowired
    private GameCommentService gameCommentService;
    /*
        评论列表
        /client/v1/game/comment/list/{inviteId}
     */
    @RequestMapping("/list/{inviteId}")
    public Result list(@PathVariable Long inviteId, @ModelAttribute QueryDTO queryDTO) {
        PageResult<GameCommentVo> userSimpleVO = gameCommentService.list(inviteId, queryDTO);
        return Result.success("获取约球列表成功",userSimpleVO);
    }
    /*
        发表评论
        /client/v1/game/comment/publish
     */
    @PostMapping("/publish")
    public Result publish(@RequestHeader("Authorization") String token, @RequestBody @Validated PublishCommentDTO publishCommentDTO) {
        log.info("发布评论");
        Integer commentId = gameCommentService.publish(publishCommentDTO, token);
        return Result.success("发布约球评论成功", commentId);
    }
}
