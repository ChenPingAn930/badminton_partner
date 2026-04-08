package com.badminton.common.minio.service;

import io.minio.BucketExistsArgs;
import io.minio.GetObjectArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import io.minio.StatObjectArgs;
import io.minio.StatObjectResponse;
import io.minio.errors.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * MinIO 文件服务类
 */
@Slf4j
@Service
public class MinioService {
    
    @Autowired
    private MinioClient minioClient;
    
    @Autowired
    private com.badminton.common.minio.config.MinioProperties minioProperties;
    
    @Autowired
    private com.badminton.common.minio.util.MinioUrlUtil minioUrlUtil;
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy/MM/dd");
    
    /**
     * 检查存储桶是否存在，不存在则创建
     */
    public void checkAndCreateBucket(String bucketName) throws Exception {
        boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        
        if (!exists) {
            log.info("存储桶 {} 不存在，开始创建", bucketName);
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            
            // 设置存储桶策略为公共读（可选）
            // setBucketPolicy(bucketName);
            
            log.info("存储桶 {} 创建成功", bucketName);
        } else {
            log.debug("存储桶 {} 已存在", bucketName);
        }
    }
    
    /**
     * 上传文件（使用默认存储桶）
     * 
     * @param file 上传的文件
     * @return 文件访问路径
     */
    public String uploadFile(MultipartFile file) throws Exception {
        return uploadFile(minioProperties.getBucketName(), file);
    }
    
    /**
     * 上传文件到指定存储桶
     * 
     * @param bucketName 存储桶名称
     * @param file 上传的文件
     * @return 文件访问路径
     */
    public String uploadFile(String bucketName, MultipartFile file) throws Exception {
        // 1. 校验文件
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("上传文件不能为空");
        }
        
        // 2. 生成文件名（使用时间戳 + UUID 避免重名）
        String originalFilename = file.getOriginalFilename();
        String extension = getFileExtension(originalFilename);
        String fileName = generateFileName() + extension;
        
        // 3. 构建对象路径（按日期分目录存储）
        String objectPath = buildObjectPath(fileName);
        
        // 4. 确保存储桶存在
        checkAndCreateBucket(bucketName);
        
        // 5. 上传文件
        log.info("开始上传文件：{}, 大小：{} bytes, 类型：{}", 
                objectPath, file.getSize(), file.getContentType());
        
        minioClient.putObject(
            PutObjectArgs.builder()
                .bucket(bucketName)
                .object(objectPath)
                .stream(file.getInputStream(), file.getSize(), -1)
                .contentType(file.getContentType())
                .build()
        );
        
        log.info("文件上传成功：{}/{}", bucketName, objectPath);
        
        // 6. 返回文件访问 URL（使用工具类生成）
        return minioUrlUtil.getFileUrl(bucketName, objectPath);
    }
    
    /**
     * 上传文件（自定义路径）
     */
    public String uploadFile(String bucketName, String objectPath, InputStream inputStream, long size, String contentType) throws Exception {
        // 确保存储桶存在
        checkAndCreateBucket(bucketName);
        
        log.info("开始上传文件：{}, 大小：{} bytes", objectPath, size);
        
        minioClient.putObject(
            PutObjectArgs.builder()
                .bucket(bucketName)
                .object(objectPath)
                .stream(inputStream, size, -1)
                .contentType(contentType)
                .build()
        );
        
        log.info("文件上传成功：{}/{}", bucketName, objectPath);
        
        return minioUrlUtil.getFileUrl(bucketName, objectPath);
    }
    
    /**
     * 下载文件
     * 
     * @param bucketName 存储桶名称
     * @param objectPath 对象路径
     * @return 文件输入流
     */
    public InputStream downloadFile(String bucketName, String objectPath) throws Exception {
        log.info("下载文件：{}/{}", bucketName, objectPath);
        
        return minioClient.getObject(
            GetObjectArgs.builder()
                .bucket(bucketName)
                .object(objectPath)
                .build()
        );
    }
    
    /**
     * 获取文件信息
     */
    public StatObjectResponse getFileInfo(String bucketName, String objectPath) throws Exception {
        return minioClient.statObject(
            StatObjectArgs.builder()
                .bucket(bucketName)
                .object(objectPath)
                .build()
        );
    }
    
    /**
     * 删除文件
     * 
     * @param bucketName 存储桶名称
     * @param objectPath 对象路径
     */
    public void deleteFile(String bucketName, String objectPath) throws Exception {
        log.info("删除文件：{}/{}", bucketName, objectPath);
        
        minioClient.removeObject(
            RemoveObjectArgs.builder()
                .bucket(bucketName)
                .object(objectPath)
                .build()
        );
        
        log.info("文件删除成功：{}/{}", bucketName, objectPath);
    }
    
    /**
     * 删除文件（使用默认存储桶）
     */
    public void deleteFile(String objectPath) throws Exception {
        deleteFile(minioProperties.getBucketName(), objectPath);
    }
    
    /**
     * 判断文件是否存在
     */
    public boolean isFileExist(String bucketName, String objectPath) {
        try {
            StatObjectResponse statObjectResp = minioClient.statObject(
                StatObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectPath)
                    .build()
            );
            return statObjectResp != null && statObjectResp.size() > 0;
        } catch (Exception e) {
            log.debug("文件不存在：{}/{}", bucketName, objectPath);
            return false;
        }
    }
    
    /**
     * 获取文件访问 URL（已废弃，请使用 MinioUrlUtil）
     * @deprecated 使用 {@link MinioUrlUtil#getFileUrl(String, String)} 代替
     */
    @Deprecated
    public String getFileUrl(String bucketName, String objectPath) {
        // 如果 MinIO 配置了 Nginx 反向代理或 CDN，这里应该返回外部访问地址
        // 目前直接返回相对路径，前端拼接 MinIO 地址即可
        return "/" + bucketName + "/" + objectPath;
    }
    
    /**
     * 生成文件名（UUID + 时间戳）
     */
    private String generateFileName() {
        return UUID.randomUUID().toString().replace("-", "") + "_" + System.currentTimeMillis();
    }
    
    /**
     * 获取文件扩展名
     */
    private String getFileExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf(".")).toLowerCase();
    }
    
    /**
     * 构建对象存储路径（按日期分目录）
     */
    private String buildObjectPath(String fileName) {
        String datePath = DATE_FORMAT.format(new Date());
        return datePath + "/" + fileName;
    }
    
}
