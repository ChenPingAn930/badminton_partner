package com.badminton.service.user.controller;

import com.badminton.common.core.dto.UserDTO;
import com.badminton.service.user.entity.User;
import com.badminton.service.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户内部接口控制器（供其他微服务通过 Feign 调用）
 * 注意：这些接口不对外暴露，仅用于微服务间通信
 */
@Slf4j
@RestController
@RequestMapping("/internal/user")
public class UserInternalController {
    
    @Autowired
    private UserService userService;

    /**
     * 根据 userKey 查询用户信息
     * 
     * @param userKey 用户唯一标识
     * @return 用户DTO
     */
    @GetMapping("/by-key/{userKey}")
    public UserDTO getUserByUserKey(@PathVariable String userKey) {
        log.info("内部接口：根据 userKey 查询用户，userKey: {}", userKey);
        User user = userService.getUserByUserKey(userKey);
        return convertToDTO(user);
    }

    /**
     * 根据 userId 查询用户信息
     * 
     * @param userId 用户ID
     * @return 用户DTO
     */
    @GetMapping("/by-id/{userId}")
    public UserDTO getUserById(@PathVariable Long userId) {
        log.debug("内部接口：根据 userId 查询用户，userId: {}", userId);
        User user = userService.getUserById(userId);
        return convertToDTO(user);
    }
    
    /**
     * 将 User 实体转换为 UserDTO
     */
    private UserDTO convertToDTO(User user) {
        if (user == null) {
            return null;
        }
        UserDTO dto = new UserDTO();
        BeanUtils.copyProperties(user, dto);
        return dto;
    }
}
