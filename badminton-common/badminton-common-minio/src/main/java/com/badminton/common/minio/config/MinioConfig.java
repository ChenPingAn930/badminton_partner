package com.badminton.common.minio.config;

import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MinIO 配置类
 */
@Slf4j
@Configuration
public class MinioConfig {
    
    @Autowired
    private MinioProperties minioProperties;
    
    /**
     * 配置 MinioClient Bean
     */
    @Bean
    public MinioClient minioClient() {
        log.info("初始化 MinioClient，endpoint: {}", minioProperties.getEndpoint());
        
        return MinioClient.builder()
                .endpoint(minioProperties.getEndpoint())
                .credentials(minioProperties.getAccessKey(), minioProperties.getSecretKey())
                .build();
    }
    
}
