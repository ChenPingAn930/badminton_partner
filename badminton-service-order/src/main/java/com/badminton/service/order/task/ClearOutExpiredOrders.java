package com.badminton.service.order.task;

import com.badminton.service.order.entity.CourtBookingLock;
import com.badminton.service.order.mapper.CourtBookingLockMapper;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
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
    
    @Autowired
    private RedissonClient redisson;
    /**
     * 定时清理过期订单
     * 每 30 分钟执行一次
     */
    @Scheduled(cron = "0 30 * * * ?")
    public void clearOutExpiredOrders() {
        // 尝试获取分布式锁，防止多实例重复执行
        RLock lock = redisson.getLock("task:clear-expired-orders");
        boolean locked = false;
        try {
            // 尝试获取锁：不等待，持有60秒
            locked = lock.tryLock(0, 60, java.util.concurrent.TimeUnit.SECONDS);
            
            if (!locked) {
                log.info("其他实例正在执行清理任务，跳过本次执行");
                return;  // 直接返回，不执行清理
            }
            
            log.info("成功获取定时任务锁，开始清理过期订单...");
            
            // 获取当前时间
            Date currentTime = new Date();
            
            // 调用 Mapper 方法清理过期订单
            int count = courtBookingLockMapper.clearOutExpiredOrders(currentTime);
            
            log.info("定时清理过期订单任务执行完成，共清理 {} 条记录", count);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("获取定时任务锁被中断", e);
        } catch (Exception e) {
            log.error("定时清理过期订单任务执行失败", e);
        } finally {
            // 释放锁
            if (locked) {
                lock.unlock();
                log.debug("释放定时任务锁");
            }
        }
    }
}
