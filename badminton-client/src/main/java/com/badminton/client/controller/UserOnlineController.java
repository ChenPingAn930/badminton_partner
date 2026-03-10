package com.badminton.client.controller;

import com.badminton.common.core.domain.dto.UserOnlineStatusDTO;
import com.badminton.common.database.entity.User;
import com.badminton.service.user.service.UserOnlineService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户模块：提供在线状态查询接口（供其他模块调用）
 */
@RestController
@RequestMapping("/user/online")
public class UserOnlineController {
    @Autowired
    private UserOnlineService userOnlineService;

    /**
     * 对外接口：查询用户在线状态（供通知/约球模块调用）
     */
    @GetMapping("/status/{userId}")
    public UserOnlineStatusDTO getOnlineStatus(@PathVariable Long userId) {
        // 直接调用业务层方法，Controller只做“请求转发”
        return userOnlineService.getOnlineStatus(userId);
    }
}
