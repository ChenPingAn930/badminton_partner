package com.badminton.common.core.constant;

/**
 * 通用常量
 */
public interface Constant {
    
    /**
     * UTF-8 字符集
     */
    String UTF8 = "UTF-8";
    
    /**
     * GBK 字符集
     */
    String GBK = "GBK";
    
    /**
     * 请求头：授权
     */
    String AUTHORIZATION = "Authorization";
    
    /**
     * 请求头：Bearer前缀
     */
    String BEARER_PREFIX = "Bearer ";
    
    /**
     * 管理端接口前缀
     */
    String ADMIN_PREFIX = "/admin/v1";
    
    /**
     * C端接口前缀
     */
    String CLIENT_PREFIX = "/client/v1";
    
    /**
     * 服务间接口前缀
     */
    String SERVICE_PREFIX = "/service/v1";
    
    /**
     * 成功标记
     */
    Integer SUCCESS = 200;
    
    /**
     * 失败标记
     */
    Integer FAIL = 500;
    
    /**
     * 默认页码
     */
    Integer DEFAULT_PAGE_NUM = 1;
    
    /**
     * 默认每页条数
     */
    Integer DEFAULT_PAGE_SIZE = 10;
    
    /**
     * C端默认每页条数
     */
    Integer DEFAULT_CLIENT_PAGE_SIZE = 20;
    
}
