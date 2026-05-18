package com.badminton.common.core.feign;

import com.badminton.common.core.domain.dto.UserOnlineStatusDTO;
import com.badminton.common.core.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户服务 Feign 客户端
 * 使用示例：
 * @Autowired
 * private UserFeignClient userFeignClient;
 * 
 * User user = userFeignClient.getUserByUserKey(userKey);
 */
@FeignClient(name = "user-service", path = "/internal/user", contextId = "userFeignClient")
public interface UserFeignClient {
    
    /**
     * 根据 userKey 查询用户信息
     * 
     * @param userKey 用户唯一标识
     * @return 用户DTO
     */
    @GetMapping("/by-key/{userKey}")
    UserDTO getUserByUserKey(@PathVariable("userKey") String userKey);
    
    /**
     * 根据 userId 查询用户信息
     * 
     * @param userId 用户ID
     * @return 用户DTO
     */
    @GetMapping("/by-id/{userId}")
    UserDTO getUserById(@PathVariable("userId") Long userId);

    /**
     * 查询用户在线状态
     * @param userId 用户ID
     * @return UserOnlineStatusDTO
     */
    @GetMapping("/status/{userId}")
    UserOnlineStatusDTO getOnlineStatus(@PathVariable("userId") Long userId);
}
