package com.badminton.service.game;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

/**
 * 约球服务启动类
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.badminton.common.core.feign"})
@ComponentScan(basePackages = {"com.badminton.service.game", "com.badminton.common"})
@MapperScan({"com.badminton.service.game.mapper", "com.badminton.common.database.mapper"})
public class GameServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GameServiceApplication.class, args);
    }
}
