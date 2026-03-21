package com.badminton.service.order.task;

import com.badminton.common.database.entity.CourtBookingLock;
import com.badminton.common.database.mapper.CourtBookingLockMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 定时清理过期订单任务
 */
@Slf4j
@Component
public class ClearOutExpiredOrders {
    
    @Autowired
    private CourtBookingLockMapper courtBookingLockMapper;
    
    /**
     * 定时清理过期订单
     * 每 30 分钟执行一次
     */
    //@Scheduled(cron = "0 0/30 * * * ?")
    @Scheduled(cron = "0 30 * * * ?")
    public void clearOutExpiredOrders() {
        try {
            log.info("开始执行定时清理过期订单任务...");
            
            // 获取当前时间
            Date currentTime = new Date();
            
            // 调用 Mapper 方法清理过期订单
            int count = courtBookingLockMapper.clearOutExpiredOrders(currentTime);
            
            log.info("定时清理过期订单任务执行完成，共清理 {} 条记录", count);
        } catch (Exception e) {
            log.error("定时清理过期订单任务执行失败", e);
        }
    }
}
