package com.badminton.common.minio.vo;

import lombok.Data;

/**
 * 文件上传响应 VO
 */
@Data
public class FileUploadVO {
    
    /**
     * 文件访问 URL
     */
    private String url;
    
    /**
     * 文件名称
     */
    private String name;
    
    /**
     * 是否上传成功
     */
    private Boolean success;
    
}
