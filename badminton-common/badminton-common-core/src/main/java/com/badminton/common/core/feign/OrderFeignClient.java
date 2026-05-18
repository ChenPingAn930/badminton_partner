package com.badminton.common.core.feign;

import com.badminton.common.core.dto.CourtBookingDTO;
import com.badminton.common.core.dto.MyBookingDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 订单服务 Feign 客户端
 * 使用示例：
 * @Autowired
 * private OrderFeignClient orderFeignClient;
 * 
 * PageResult<MyBookingDTO> result = orderFeignClient.getMyBookings(userId, pageNum, pageSize, status);
 */
@FeignClient(name = "order-service", path = "/internal/order", contextId = "orderFeignClient")
public interface OrderFeignClient {
    
    /**
     * 查询用户的预约列表（分页）
     * 
     * @param userId 用户ID
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @param status 状态（可选）
     * @return 分页结果
     */
    @GetMapping("/bookings/user/{userId}")
    Result<PageResult<MyBookingDTO>> getMyBookings(
        @PathVariable("userId") Long userId,
        @RequestParam("pageNum") Integer pageNum,
        @RequestParam("pageSize") Integer pageSize,
        @RequestParam(value = "status", required = false) Integer status
    );
    
    /**
     * 查询指定场地在指定日期的已预约列表
     * 
     * @param courtCourtId 场地ID
     * @param bookingDate 预约日期
     * @param status 状态
     * @return 预约列表
     */
    @GetMapping("/bookings/by-court-court")
    Result<java.util.List<CourtBookingDTO>> getBookingsByCourtCourt(
        @RequestParam("courtCourtId") Long courtCourtId,
        @RequestParam("bookingDate") String bookingDate,
        @RequestParam(value = "status", required = false) Integer status
    );
}
