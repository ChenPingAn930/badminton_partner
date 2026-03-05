package com.badminton.common.core.exception;

import com.badminton.common.core.constant.HttpStatus;
import com.badminton.common.core.result.Result;

/**
 * 业务异常
 * 适配接口文档的错误码
 */
public class BusinessException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 错误码
     */
    private Integer code;
    
    /**
     * 错误提示
     */
    private String message;
    
    /**
     * 错误明细
     */
    private String detailMessage;
    
    public BusinessException() {
    }
    
    public BusinessException(String message) {
        this.message = message;
    }
    
    public BusinessException(String message, Integer code) {
        this.message = message;
        this.code = code;
    }
    
    public BusinessException(String message, Throwable e) {
        super(message, e);
        this.message = message;
    }
    
    public BusinessException(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    
    public BusinessException(String message, String detailMessage) {
        this.message = message;
        this.detailMessage = detailMessage;
    }
    
    public BusinessException(Integer code, String message, String detailMessage) {
        this.code = code;
        this.message = message;
        this.detailMessage = detailMessage;
    }
    
    // 添加接受HttpStatus参数的构造函数
    public BusinessException(HttpStatus httpStatus, String message) {
        this.code = httpStatus.getCode();
        this.message = message;
    }
    
    @Override
    public String getMessage() {
        return message;
    }
    
    public Result<Void> toResult() {
        return Result.error(code, message);
    }
    
    // 手动添加getter方法以解决Lombok兼容性问题
    public Integer getCode() {
        return code;
    }
    
    public String getDetailMessage() {
        return detailMessage;
    }
    
}
