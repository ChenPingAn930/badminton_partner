package com.badminton.common.minio.dto;

import lombok.Data;

/**
 * 文件上传响应 DTO
 */
@Data
public class FileUploadResponse {
    
    /**
     * 文件访问路径
     */
    private String filePath;
    
    /**
     * 文件原始名称
     */
    private String originalFilename;
    
    /**
     * 文件大小（bytes）
     */
    private Long fileSize;
    
    /**
     * 文件类型
     */
    private String contentType;
    
    public FileUploadResponse() {
    }
    
    public FileUploadResponse(String filePath, String originalFilename, Long fileSize, String contentType) {
        this.filePath = filePath;
        this.originalFilename = originalFilename;
        this.fileSize = fileSize;
        this.contentType = contentType;
    }
    
}
