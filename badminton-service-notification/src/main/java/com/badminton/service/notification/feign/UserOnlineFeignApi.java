//package com.badminton.service.notification.feign;
//
//import com.badminton.common.core.domain.dto.UserOnlineStatusDTO;
//import org.springframework.web.bind.annotation.PathVariable;
//
///**
// * Feign接口：通知模块调用用户服务的在线状态查询接口
// * @FeignClient(value = "badminton-service-user") → 被调用的服务名（用户模块）
// */
//@FeignClient(value = "badminton-service-user") // 必须和用户模块的服务名一致
//public class UserOnlineFeignApi {
//    UserOnlineStatusDTO getOnlineStatus(@PathVariable("userId") Long userId);
//}
