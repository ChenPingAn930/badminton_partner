package com.badminton.service.user.task;

import com.badminton.service.user.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 定时清理过期用户状态任务
 */
@Slf4j
@Component
public class ClearExpiredUserStatusTask {
    
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RedissonClient redisson;
    /**
     * 定时清理过期用户状态
     * 每 5 分钟执行一次
     */
    @Scheduled(cron = "0 0/1 * * * ?")
    public void clearTheStatusOfExpiredUsers() {
        // 尝试获取分布式锁，防止多实例重复执行
        RLock lock = redisson.getLock("task:clear-user-status");
        boolean locked = false;
        try {
            // 尝试获取锁：不等待，持有60秒
            locked = lock.tryLock(0, 60, java.util.concurrent.TimeUnit.SECONDS);
            if (!locked) {
                log.info("其他实例正在执行清理任务，跳过本次执行");
                return;  // 直接返回，不执行清理
            }
            log.info("开始执行定时清理过期用户状态任务...");
            // 计算超时时间阈值（当前时间 - 2 分钟）
            LocalDateTime timeoutTime = LocalDateTime.now().minusMinutes(2);
            // 调用 Mapper 方法清理过期用户状态
            int count = userMapper.clearTheStatusOfExpiredUsers(timeoutTime);
            
            log.info("定时清理过期用户状态任务执行完成，共清理 {} 条记录", count);
        } catch (Exception e) {
            log.error("定时清理过期用户状态任务执行失败", e);
        } finally {
            // 释放锁
            if (locked) {
                lock.unlock();
                log.debug("释放定时任务锁");
            }
        }
    }
}
