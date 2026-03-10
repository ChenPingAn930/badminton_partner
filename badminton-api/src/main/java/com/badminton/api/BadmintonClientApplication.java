package com.badminton.api;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * 客户端启动类
 * 端口：8081
 * 接口前缀：/client/v1/
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.badminton")
@MapperScan(basePackages = {"com.badminton.common.database.mapper", "com.badminton.*.mapper"})
public class BadmintonClientApplication {
    public static void main(String[] args) {
        SpringApplication.run(BadmintonClientApplication.class, args);
        System.out.println("客户端启动成功，端口：8081");
    }
}