package com.badminton.common.minio.controller;

import com.badminton.common.core.result.Result;
import com.badminton.common.minio.service.MinioService;
import com.badminton.common.minio.vo.FileUploadVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * 文件上传 Controller
 */
@Slf4j
@RestController
@RequestMapping("/client/v1/file")
public class FileUploadController {
    
    @Autowired
    private MinioService minioService;
    
    /**
     * 单文件上传
     * 
     * @param file 上传的文件
     * @return 文件上传响应
     */
    @PostMapping("/upload")
    public Result<FileUploadVO> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            log.info("接收到文件上传请求，文件名：{}, 大小：{}", 
                    file.getOriginalFilename(), file.getSize());
            
            // 调用 MinIO 服务上传文件
            String filePath = minioService.uploadFile(file);
            
            // 构建响应 VO
            FileUploadVO vo = new FileUploadVO();
            vo.setUrl(filePath);
            vo.setName(file.getOriginalFilename());
            vo.setSuccess(true);
            
            log.info("文件上传成功：{}", filePath);
            return Result.success("上传成功", vo);
            
        } catch (Exception e) {
            log.error("文件上传失败", e);
            
            // 构建失败响应
            FileUploadVO vo = new FileUploadVO();
            vo.setUrl(null);
            vo.setName(file.getOriginalFilename());
            vo.setSuccess(false);
            
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 多文件上传
     * 
     * @param files 上传的文件列表
     * @return 文件上传响应列表
     */
    @PostMapping("/uploads")
    public Result<List<FileUploadVO>> uploadFiles(@RequestParam("files") MultipartFile[] files) {
        try {
            log.info("接收到多文件上传请求，文件数量：{}", files.length);
            
            List<FileUploadVO> responses = new ArrayList<>();
            
            for (MultipartFile file : files) {
                if (!file.isEmpty()) {
                    String filePath = minioService.uploadFile(file);
                    
                    FileUploadVO vo = new FileUploadVO();
                    vo.setUrl(filePath);
                    vo.setName(file.getOriginalFilename());
                    vo.setSuccess(true);
                    
                    responses.add(vo);
                }
            }
            
            log.info("多文件上传成功，成功数量：{}", responses.size());
            return Result.success("上传成功", responses);
            
        } catch (Exception e) {
            log.error("多文件上传失败", e);
            return Result.error("多文件上传失败：" + e.getMessage());
        }
    }
    
}
