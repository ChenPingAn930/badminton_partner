package com.badminton.service.notification.controller;

import com.badminton.common.core.result.Result;
import com.badminton.service.notification.domain.dto.NotificationQueryDTO;
import com.badminton.service.notification.domain.vo.UnreadCountVO;
import com.badminton.service.notification.service.GameNotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 通知模块：提供通知列表查询接口
 */
@Slf4j
@RestController
@RequestMapping("/client/v1/notification")
public class NotificationController {
    
    @Autowired
    private GameNotificationService gameNotificationService;
    
    /**
     * 获取通知列表
     * GET /client/v1/notification/list
     */
    @GetMapping("/list")
    public Result list(@RequestHeader("Authorization") String token,
                      @ModelAttribute NotificationQueryDTO queryDTO) {
        log.info("获取通知列表，查询条件：{}", queryDTO);
        return Result.success("操作成功", gameNotificationService.list(token, queryDTO));
    }
    
    /**
     * 获取未读消息数量
     * GET /client/v1/notification/unread/count
     */
    @GetMapping("/unread/count")
    public Result<UnreadCountVO> getUnreadCount(@RequestHeader("Authorization") String token) {
        log.info("获取未读消息数量");
        return Result.success("操作成功", gameNotificationService.getUnreadCount(token));
    }
    
    /**
     * 标记消息为已读
     * PUT /client/v1/notification/read/{id}
     */
    @PutMapping("/read/{id}")
    public Result<Integer> markAsRead(@PathVariable("id") Long messageId,
                                      @RequestHeader("Authorization") String token) {
        log.info("标记消息为已读，messageId={}", messageId);
        Integer i = gameNotificationService.markAsRead(token, messageId);
        return Result.success("标记成功", i);
    }
    
    /**
     * 标记所有消息为已读
     * PUT /client/v1/notification/read/all
     */
    @PutMapping("/read/all")
    public Result<Integer> markAllAsRead(@RequestHeader("Authorization") String token) {
        log.info("标记所有消息为已读");
        Integer i = gameNotificationService.markAllAsRead(token);
        return Result.success("标记成功", i);
    }
    
    /**
     * 删除消息
     * DELETE /client/v1/notification/{id}
     */
    @DeleteMapping("/{id}")
    public Result<Integer> deleteMessage(@PathVariable("id") Long messageId,
                                      @RequestHeader("Authorization") String token) {
        log.info("删除消息，messageId={}", messageId);
        Integer i = gameNotificationService.deleteMessage(token, messageId);
        return Result.success("删除成功", i);
    }
}
