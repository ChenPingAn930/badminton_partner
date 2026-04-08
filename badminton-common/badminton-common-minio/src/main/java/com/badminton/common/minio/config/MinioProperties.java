package com.badminton.common.minio.config;

import io.minio.MinioClient;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * MinIO 配置属性
 */
@Data
@Component
@ConfigurationProperties(prefix = "minio")
public class MinioProperties {
    
    /**
     * MinIO 服务器地址
     */
    private String endpoint;
    
    /**
     * 访问密钥（用户名）
     */
    private String accessKey;
    
    /**
     * 秘密密钥（密码）
     */
    private String secretKey;
    
    /**
     * 默认存储桶名称
     */
    private String bucketName;
    
    /**
     * 外部访问的 MinIO 地址（用于生成文件 URL）
     * 例如：http://26.88.17.21:9090 或通过 Nginx 代理后的域名
     * 如果为空，则使用 endpoint
     */
    private String publicEndpoint;
    
}
