package com.cpa.badmintonserviceplatformai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

/**
 * 平台AI服务启动类
 * 提供基于Spring AI的智能对话功能，集成阿里云百炼平台大模型
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.cpa.badmintonserviceplatformai.feign", "com.badminton.common.core.feign"})
@MapperScan("com.cpa.badmintonserviceplatformai.mapper")  // 扫描Mapper接口
@ComponentScan(
    basePackages = {"com.cpa.badmintonserviceplatformai", "com.badminton.common"},
    excludeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = com.badminton.common.core.exception.GlobalExceptionHandler.class
    )
)
public class BadmintonServicePlatformAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BadmintonServicePlatformAiApplication.class, args);
        System.out.println("启动成功");
    }
}
