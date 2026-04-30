package com.badminton.common.redis.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Redisson 配置类
 * 用于创建分布式锁所需的 RedissonClient Bean
 */
@Configuration
public class RedissonConfig {

    @Value("${spring.redis.host:localhost}")
    private String redisHost;

    @Value("${spring.redis.port:6379}")
    private int redisPort;

    @Value("${spring.redis.password:}")
    private String redisPassword;

    @Value("${spring.redis.database:0}")
    private int database;

    /**
     * 创建 RedissonClient Bean
     * 
     * @return RedissonClient 实例
     */
    @Bean(destroyMethod = "shutdown")
    public RedissonClient redissonClient() {
        Config config = new Config();
        
        // 构建 Redis 地址
        String address = "redis://" + redisHost + ":" + redisPort;
        
        // 配置单节点模式
        config.useSingleServer()
              .setAddress(address)
              .setDatabase(database)
              .setConnectionMinimumIdleSize(10)  // 最小空闲连接数
              .setConnectionPoolSize(64)          // 连接池大小
              .setTimeout(3000);                  // 命令等待超时时间（毫秒）
        
        // 如果有密码，设置密码
        if (redisPassword != null && !redisPassword.isEmpty()) {
            config.useSingleServer().setPassword(redisPassword);
        }
        
        return Redisson.create(config);
    }
}
