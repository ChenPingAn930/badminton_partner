package com.badminton.common.core.util;

import lombok.extern.slf4j.Slf4j;

/**
 * 雪花算法 (Snowflake) ID 生成工具类
 * 
 * 生成的 ID 特点:
 * 1. 全局唯一 (基于时间戳 + 机器 ID+ 序列号)
 * 2. 趋势递增 (有利于数据库索引性能)
 * 3. 长度固定 (64 位长整型，最大 19 位数字)
 * 
 * ID 结构 (共 64 位):
 * - 符号位 (1 位): 固定为 0
 * - 时间戳 (41 位): 毫秒级时间戳，可使用约 69 年
 * - 机器 ID (5 位): 支持 32 台机器/节点
 * - 数据中心 ID (5 位): 支持 32 个数据中心
 * - 序列号 (12 位): 每毫秒内可生成 4096 个 ID
 * 
 * @author badminton-platform
 */
@Slf4j
public class SnowflakeIdGenerator {
    
    /**
     * 起始时间戳 (2026-01-01 00:00:00 UTC)
     * 可以根据项目需求调整
     */
    private static final long START_TIMESTAMP = 1735689600000L;
    
    /**
     * 机器 ID 位数 (5 位：支持 32 台机器)
     */
    private static final long MACHINE_BITS = 5L;
    
    /**
     * 数据中心 ID 位数 (5 位：支持 32 个数据中心)
     */
    private static final long DATA_CENTER_BITS = 5L;
    
    /**
     * 序列号位数 (12 位：每毫秒 4096 个 ID)
     */
    private static final long SEQUENCE_BITS = 12L;
    
    /**
     * 机器 ID 最大值 (31)
     */
    private static final long MAX_MACHINE_ID = ~(-1L << MACHINE_BITS);
    
    /**
     * 数据中心 ID 最大值 (31)
     */
    private static final long MAX_DATA_CENTER_ID = ~(-1L << DATA_CENTER_BITS);
    
    /**
     * 序列号最大值 (4095)
     */
    private static final long MAX_SEQUENCE = ~(-1L << SEQUENCE_BITS);
    
    /**
     * 机器 ID 位移量 (12 位)
     */
    private static final long MACHINE_SHIFT = SEQUENCE_BITS;
    
    /**
     * 数据中心 ID 位移量 (12 + 5 = 17 位)
     */
    private static final long DATA_CENTER_SHIFT = SEQUENCE_BITS + MACHINE_BITS;
    
    /**
     * 时间戳位移量 (12 + 5 + 5 = 22 位)
     */
    private static final long TIMESTAMP_SHIFT = SEQUENCE_BITS + MACHINE_BITS + DATA_CENTER_BITS;
    
    /**
     * 当前机器 ID (默认 0)
     * 在分布式环境中，不同机器应配置不同的值 (0-31)
     */
    private final long machineId;
    
    /**
     * 当前数据中心 ID (默认 0)
     * 在分布式环境中，不同数据中心应配置不同的值 (0-31)
     */
    private final long dataCenterId;
    
    /**
     * 序列号 (每毫秒内递增)
     */
    private long sequence = 0L;
    
    /**
     * 上次生成 ID 的时间戳
     */
    private long lastTimestamp = -1L;
    
    /**
     * 单例实例 (默认配置：machineId=0, dataCenterId=0)
     */
    private static final SnowflakeIdGenerator INSTANCE = new SnowflakeIdGenerator(0, 0);
    
    /**
     * 私有构造函数
     * 
     * @param machineId 机器 ID (0-31)
     * @param dataCenterId 数据中心 ID (0-31)
     */
    private SnowflakeIdGenerator(long machineId, long dataCenterId) {
        // 校验机器 ID
        if (machineId < 0 || machineId > MAX_MACHINE_ID) {
            throw new IllegalArgumentException(
                String.format("机器 ID 必须在 0-%d 之间，当前值：%d", MAX_MACHINE_ID, machineId));
        }
        
        // 校验数据中心 ID
        if (dataCenterId < 0 || dataCenterId > MAX_DATA_CENTER_ID) {
            throw new IllegalArgumentException(
                String.format("数据中心 ID 必须在 0-%d 之间，当前值：%d", MAX_DATA_CENTER_ID, dataCenterId));
        }
        
        this.machineId = machineId;
        this.dataCenterId = dataCenterId;
        
        log.info("雪花算法初始化成功 - 机器 ID: {}, 数据中心 ID: {}", machineId, dataCenterId);
    }
    
    /**
     * 获取单例实例 (默认配置)
     * 
     * @return SnowflakeIdGenerator 实例
     */
   public static SnowflakeIdGenerator getInstance() {
        return INSTANCE;
    }
    
    /**
     * 获取自定义配置的实例
     * 
     * @param machineId 机器 ID (0-31)
     * @param dataCenterId 数据中心 ID (0-31)
     * @return SnowflakeIdGenerator 实例
     */
   public static SnowflakeIdGenerator getInstance(long machineId, long dataCenterId) {
        return new SnowflakeIdGenerator(machineId, dataCenterId);
    }
    
    /**
     * 生成下一个雪花算法 ID
     * 
     * @return 64 位长整型 ID
     */
   public synchronized long nextId() {
        long currentTimestamp = System.currentTimeMillis();
        
        // 时钟回拨检查
        if (currentTimestamp < lastTimestamp) {
            throw new RuntimeException(
                String.format("时钟回拨！上次时间戳：%d, 当前时间戳：%d", lastTimestamp, currentTimestamp));
        }
        
        // 同一毫秒内，序列号递增
        if (currentTimestamp == lastTimestamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            
            // 如果序列号溢出，等待下一毫秒
            if (sequence == 0) {
                currentTimestamp = waitForNextMillis(lastTimestamp);
            }
        } else {
            // 不同毫秒，重置序列号
            sequence = 0L;
        }
        
        lastTimestamp = currentTimestamp;
        
        // 组装 ID
        return ((currentTimestamp - START_TIMESTAMP) << TIMESTAMP_SHIFT)
                | (dataCenterId << DATA_CENTER_SHIFT)
                | (machineId << MACHINE_SHIFT)
                | sequence;
    }
    
    /**
     * 生成下一个雪花算法 ID (字符串格式)
     * 
     * @return 字符串格式的 ID
     */
   public synchronized String nextIdAsString() {
        return String.valueOf(nextId());
    }
    
    /**
     * 批量生成 ID
     * 
     * @param count 需要生成的 ID 数量
     * @return ID 数组
     */
   public synchronized long[] nextIds(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("生成数量必须大于 0");
        }
        
        long[] ids = new long[count];
        for (int i = 0; i < count; i++) {
            ids[i] = nextId();
        }
        return ids;
    }
    
    /**
     * 阻塞等待直到下一毫秒
     * 
     * @param lastTimestamp 上次时间戳
     * @return 下一毫秒的时间戳
     */
    private long waitForNextMillis(long lastTimestamp) {
        long timestamp = System.currentTimeMillis();
        while (timestamp <= lastTimestamp) {
            timestamp = System.currentTimeMillis();
            // 短暂休眠，避免 CPU 空转
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.warn("等待下一毫秒时被中断", e);
            }
        }
        return timestamp;
    }
    
    /**
     * 解析雪花算法 ID 包含的信息
     * 
     * @param id 雪花算法 ID
     * @return ID 解析信息
     */
   public static IdInfo parseId(long id) {
        IdInfo info = new IdInfo();
        
        // 提取时间戳
        info.setTimestamp(((id >> TIMESTAMP_SHIFT) & ~(-1L << 41)) + START_TIMESTAMP);
        
        // 提取数据中心 ID
        info.setDataCenterId((id >> DATA_CENTER_SHIFT) & MAX_DATA_CENTER_ID);
        
        // 提取机器 ID
        info.setMachineId((id >> MACHINE_SHIFT) & MAX_MACHINE_ID);
        
        // 提取序列号
        info.setSequence(id & MAX_SEQUENCE);
        
        return info;
    }
    
    /**
     * ID 解析信息类
     */
   public static class IdInfo {
        /**
         * 时间戳
         */
        private long timestamp;
        
        /**
         * 数据中心 ID
         */
        private long dataCenterId;
        
        /**
         * 机器 ID
         */
        private long machineId;
        
        /**
         * 序列号
         */
        private long sequence;
        
       public long getTimestamp() {
            return timestamp;
        }
        
       public void setTimestamp(long timestamp) {
            this.timestamp = timestamp;
        }
        
       public long getDataCenterId() {
            return dataCenterId;
        }
        
       public void setDataCenterId(long dataCenterId) {
            this.dataCenterId = dataCenterId;
        }
        
       public long getMachineId() {
            return machineId;
        }
        
       public void setMachineId(long machineId) {
            this.machineId = machineId;
        }
        
       public long getSequence() {
            return sequence;
        }
        
       public void setSequence(long sequence) {
            this.sequence = sequence;
        }
        
        @Override
       public String toString() {
            return String.format("IdInfo{timestamp=%d, dataCenterId=%d, machineId=%d, sequence=%d}",
                    timestamp, dataCenterId, machineId, sequence);
        }
    }
}
