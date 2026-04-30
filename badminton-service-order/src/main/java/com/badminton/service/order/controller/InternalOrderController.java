package com.badminton.service.order.controller;

import com.badminton.common.core.dto.CourtBookingDTO;
import com.badminton.common.core.dto.MyBookingDTO;
import com.badminton.common.core.result.PageResult;
import com.badminton.common.core.result.Result;
import com.badminton.service.order.entity.CourtBooking;
import com.badminton.service.order.mapper.CourtBookingMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 订单内部服务接口
 * 供其他微服务通过 Feign 调用
 */
@Slf4j
@RestController
@RequestMapping("/internal/order")
public class InternalOrderController {
    
    @Autowired
    private CourtBookingMapper courtBookingMapper;
    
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
    public Result<PageResult<MyBookingDTO>> getMyBookings(
        @PathVariable("userId") Long userId,
        @RequestParam("pageNum") Integer pageNum,
        @RequestParam("pageSize") Integer pageSize,
        @RequestParam(value = "status", required = false) Integer status
    ) {
        log.info("Feign调用：查询用户预约列表，userId={}, pageNum={}, pageSize={}, status={}", 
                userId, pageNum, pageSize, status);
        
        // 1. 创建分页对象
        Page<CourtBooking> page = new Page<>(pageNum, pageSize);
        
        // 2. 构建查询条件
        LambdaQueryWrapper<CourtBooking> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CourtBooking::getUserId, userId);
        
        if (status != null) {
            wrapper.eq(CourtBooking::getStatus, status);
        }
        
        wrapper.orderByDesc(CourtBooking::getCreatedAt);
        
        // 3. 执行分页查询
        Page<CourtBooking> resultPage = courtBookingMapper.selectPage(page, wrapper);
        
        // 4. 转换为DTO列表
        List<MyBookingDTO> dtoList = resultPage.getRecords().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        // 5. 构建分页结果
        PageResult<MyBookingDTO> pageResult = PageResult.build(
                dtoList,
                resultPage.getTotal(),
                (int) resultPage.getCurrent(),
                (int) resultPage.getSize()
        );
        
        log.info("查询完成，总记录数：{}", resultPage.getTotal());
        
        return Result.success(pageResult);
    }
    
    /**
     * 查询指定场地在指定日期的已预约列表
     * 
     * @param courtCourtId 场地ID
     * @param bookingDate 预约日期
     * @param status 状态
     * @return 预约列表
     */
    @GetMapping("/bookings/by-court-court")
    public Result<List<CourtBookingDTO>> getBookingsByCourtCourt(
        @RequestParam("courtCourtId") Long courtCourtId,
        @RequestParam("bookingDate") String bookingDate,
        @RequestParam(value = "status", required = false) Integer status
    ) {
        log.info("Feign调用：查询场地预约列表，courtCourtId={}, bookingDate={}, status={}", 
                courtCourtId, bookingDate, status);
        
        // 1. 构建查询条件
        LambdaQueryWrapper<CourtBooking> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CourtBooking::getCourtCourtId, courtCourtId)
               .eq(CourtBooking::getBookingDate, bookingDate);
        
        if (status != null) {
            wrapper.eq(CourtBooking::getStatus, status);
        }
        
        // 2. 执行查询
        List<CourtBooking> bookings = courtBookingMapper.selectList(wrapper);
        log.info("查询到 {} 条预约记录", bookings.size());
        
        // 3. 转换为 DTO 列表
        List<CourtBookingDTO> dtoList = bookings.stream()
                .map(this::convertToCourtBookingDTO)
                .collect(Collectors.toList());
        
        return Result.success(dtoList);
    }
    
    /**
     * 将CourtBooking转换为MyBookingDTO
     */
    private MyBookingDTO convertToDTO(CourtBooking booking) {
        MyBookingDTO dto = new MyBookingDTO();
        BeanUtils.copyProperties(booking, dto);
        
        // 格式化时间
        if (booking.getCreatedAt() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            dto.setCreatedAt(sdf.format(booking.getCreatedAt()));
        }
        
        return dto;
    }
    
    /**
     * 将CourtBooking转换为CourtBookingDTO
     */
    private CourtBookingDTO convertToCourtBookingDTO(CourtBooking booking) {
        CourtBookingDTO dto = new CourtBookingDTO();
        BeanUtils.copyProperties(booking, dto);
        return dto;
    }
}
