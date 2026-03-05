package com.badminton.common.core.result;

import com.badminton.common.core.constant.HttpStatus;

import java.io.Serializable;

/**
 * 统一响应结果
 * 匹配接口文档的响应格式
 */
public class Result<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer code;
    
    private String message;
    
    private T data;
    
    // 构造函数
    public Result() {}
    
    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    
    public Result(HttpStatus httpStatus, String message, T data) {
        this.code = httpStatus.getCode();
        this.message = message;
        this.data = data;
    }
    
    // Getter和Setter方法
    public Integer getCode() {
        return code;
    }
    
    public void setCode(Integer code) {
        this.code = code;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public T getData() {
        return data;
    }
    
    public void setData(T data) {
        this.data = data;
    }
    
    /**
     * 成功返回结果
     */
    public static <T> Result<T> success() {
        return new Result<T>(HttpStatus.SUCCESS, "操作成功", null);
    }
    
    /**
     * 成功返回结果
     */
    public static <T> Result<T> success(T data) {
        return new Result<T>(HttpStatus.SUCCESS, "操作成功", data);
    }
    
    /**
     * 成功返回结果
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<T>(HttpStatus.SUCCESS, message, data);
    }
    
    /**
     * 失败返回结果
     */
    public static <T> Result<T> error() {
        return new Result<T>(HttpStatus.ERROR, "操作失败", null);
    }
    
    /**
     * 失败返回结果
     */
    public static <T> Result<T> error(String message) {
        return new Result<T>(HttpStatus.ERROR, message, null);
    }
    
    /**
     * 失败返回结果
     */
    public static <T> Result<T> error(int code, String message) {
        return new Result<T>(code, message, null);
    }
    
    /**
     * 失败返回结果
     */
    public static <T> Result<T> error(HttpStatus httpStatus) {
        return new Result<T>(httpStatus.getCode(), httpStatus.getMessage(), null);
    }
    
    /**
     * 失败返回结果
     */
    public static <T> Result<T> error(HttpStatus httpStatus, String message) {
        return new Result<T>(httpStatus.getCode(), message, null);
    }
    
}
