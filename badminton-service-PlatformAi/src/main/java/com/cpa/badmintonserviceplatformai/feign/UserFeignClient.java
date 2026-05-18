package com.cpa.badmintonserviceplatformai.feign;

import com.badminton.common.core.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户服务 Feign 客户端
 */
@FeignClient(name = "user-service", path = "/internal/user", contextId = "platformAiUserFeignClient")
public interface UserFeignClient {
    
    /**
     * 根据 userKey 查询用户信息
     * 
     * @param userKey 用户唯一标识
     * @return 用户DTO
     */
    @GetMapping("/by-key/{userKey}")
    UserDTO getUserByUserKey(@PathVariable("userKey") String userKey);
}
