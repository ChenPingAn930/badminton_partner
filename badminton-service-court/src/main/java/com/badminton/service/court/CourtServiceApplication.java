package com.badminton.service.court;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

/**
 * 场馆服务启动类
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.badminton.common.core.feign"})
@ComponentScan({"com.badminton.service.court", "com.badminton.common"})
@MapperScan({"com.badminton.service.court.mapper", "com.badminton.common.database.mapper"})
@EnableCaching  // 启用 Spring Cache
public class CourtServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(CourtServiceApplication.class, args);
    }
}
