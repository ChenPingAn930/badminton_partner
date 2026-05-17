package com.cpa.badmintonserviceplatformai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 平台AI服务启动类
 * 提供基于Spring AI的智能对话功能，集成阿里云百炼平台大模型
 */
@SpringBootApplication
@EnableDiscoveryClient
public class BadmintonServicePlatformAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BadmintonServicePlatformAiApplication.class, args);
        System.out.println("启动成功");
    }
}
