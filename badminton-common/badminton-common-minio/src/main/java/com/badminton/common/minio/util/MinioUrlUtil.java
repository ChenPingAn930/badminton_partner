package com.badminton.common.minio.util;

import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.http.Method;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * MinIO URL 工具类
 * 用于生成文件访问 URL（支持预签名 URL 和公共读 URL）
 */
@Slf4j
@Component
public class MinioUrlUtil {
    
    @Autowired
    private MinioClient minioClient;
    
    @Autowired
    private com.badminton.common.minio.config.MinioProperties minioProperties;
    
    /**
     * 获取文件访问 URL
     * 
     * @param bucketName 存储桶名称
     * @param objectPath 对象路径
     * @return 文件访问 URL
     */
    public String getFileUrl(String bucketName, String objectPath) {
        // 1. 优先使用配置的公共访问地址
        String publicEndpoint = minioProperties.getPublicEndpoint();
        if (publicEndpoint != null && !publicEndpoint.isEmpty()) {
            String url = buildPublicUrl(publicEndpoint, bucketName, objectPath);
            log.debug("使用公共访问地址返回文件 URL: {}", url);
            return url;
        }
        
        // 2. 如果没有配置公共访问地址，尝试生成预签名 URL（有效期 7 天）
        try {
            String presignedUrl = generatePresignedUrl(bucketName, objectPath);
            log.debug("生成预签名 URL: {}", presignedUrl);
            return presignedUrl;
        } catch (Exception e) {
            log.warn("生成预签名 URL 失败，返回相对路径：{}", e.getMessage());
        }
        
        // 3. 兜底方案：返回相对路径
        String relativePath = buildRelativePath(bucketName, objectPath);
        log.debug("使用相对路径：{}", relativePath);
        return relativePath;
    }
    
    /**
     * 生成预签名 URL（带过期时间）
     * 
     * @param bucketName 存储桶名称
     * @param objectPath 对象路径
     * @return 预签名 URL
     * @throws Exception 生成失败的异常
     */
    public String generatePresignedUrl(String bucketName, String objectPath) throws Exception {
        // 生成有效期为 7 天的预签名 URL
        long expiryTime = TimeUnit.DAYS.toSeconds(7);
        
        String url = minioClient.getPresignedObjectUrl(
            GetPresignedObjectUrlArgs.builder()
                .method(Method.GET)
                .bucket(bucketName)
                .object(objectPath)
                .expiry((int) expiryTime)
                .build()
        );
        
        return url;
    }
    
    /**
     * 生成短期有效的预签名 URL（用于临时分享）
     * 
     * @param bucketName 存储桶名称
     * @param objectPath 对象路径
     * @param expiryMinutes 过期时间（分钟）
     * @return 预签名 URL
     * @throws Exception 生成失败的异常
     */
    public String generateTemporaryUrl(String bucketName, String objectPath, int expiryMinutes) throws Exception {
        long expiryTime = TimeUnit.MINUTES.toSeconds(expiryMinutes);
        
        String url = minioClient.getPresignedObjectUrl(
            GetPresignedObjectUrlArgs.builder()
                .method(Method.GET)
                .bucket(bucketName)
                .object(objectPath)
                .expiry((int) expiryTime)
                .build()
        );
        
        return url;
    }
    
    /**
     * 构建公共访问 URL
     * 
     * @param endpoint 公共访问端点
     * @param bucketName 存储桶名称
     * @param objectPath 对象路径
     * @return 公共访问 URL
     */
    private String buildPublicUrl(String endpoint, String bucketName, String objectPath) {
        // 移除末尾的斜杠
        if (endpoint.endsWith("/")) {
            endpoint = endpoint.substring(0, endpoint.length() - 1);
        }
        
        // 确保对象路径以 / 开头
        if (!objectPath.startsWith("/")) {
            objectPath = "/" + objectPath;
        }
        
        return endpoint + "/" + bucketName + objectPath;
    }
    
    /**
     * 构建相对路径
     * 
     * @param bucketName 存储桶名称
     * @param objectPath 对象路径
     * @return 相对路径
     */
    private String buildRelativePath(String bucketName, String objectPath) {
        return "/" + bucketName + "/" + objectPath;
    }
    
}
