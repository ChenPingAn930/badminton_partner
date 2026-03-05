package com.badminton.common.core.constant;

/**
 * 状态码常量
 * 匹配接口文档的错误码定义
 */
public enum HttpStatus {
    
    /**
     * 操作成功
     */
    SUCCESS(200, "操作成功"),
    
    /**
     * 参数错误
     */
    BAD_REQUEST(400, "参数错误"),
    
    /**
     * 未登录或登录已过期
     */
    UNAUTHORIZED(401, "未登录或登录已过期"),
    
    /**
     * 无权限
     */
    FORBIDDEN(403, "无权限"),
    
    /**
     * 资源不存在
     */
    NOT_FOUND(404, "资源不存在"),
    
    /**
     * 请求方式不支持
     */
    METHOD_NOT_SUPPORTED(405, "请求方式不支持"),
    
    /**
     * 系统内部错误
     */
    ERROR(500, "系统内部错误"),
    
    /**
     * 用户不存在
     */
    USER_NOT_EXIST(1001, "用户不存在"),
    
    /**
     * 手机号已存在
     */
    PHONE_ALREADY_EXIST(1002, "手机号已存在"),
    
    /**
     * 验证码错误或已过期
     */
    VERIFY_CODE_ERROR(1003, "验证码错误或已过期"),
    
    /**
     * 密码错误
     */
    PASSWORD_ERROR(1004, "密码错误"),
    
    /**
     * 约球不存在
     */
    INVITE_NOT_EXIST(2001, "约球不存在"),
    
    /**
     * 约球已满员
     */
    INVITE_FULL(2002, "约球已满员"),
    
    /**
     * 用户等级不符合要求
     */
    LEVEL_NOT_MATCH(2003, "用户等级不符合要求"),
    
    /**
     * 已加入该约球
     */
    ALREADY_JOINED(2004, "已加入该约球"),
    
    /**
     * 约球已开始，无法加入
     */
    INVITE_STARTED(2005, "约球已开始，无法加入"),
    
    /**
     * 只能删除自己发布的约球
     */
    NOT_OWNER(2006, "只能删除自己发布的约球"),
    
    /**
     * 约球已开始，无法删除
     */
    INVITE_CANNOT_DELETE(2007, "约球已开始，无法删除"),
    
    /**
     * 球馆不存在
     */
    COURT_NOT_EXIST(3001, "球馆不存在"),
    
    /**
     * 场地不存在
     */
    COURT_COURT_NOT_EXIST(3002, "场地不存在"),
    
    /**
     * 场地已被锁定
     */
    COURT_LOCKED(3003, "场地已被锁定"),
    
    /**
     * 场地已被预约
     */
    COURT_BOOKED(3004, "场地已被预约"),
    
    /**
     * 订单不存在
     */
    ORDER_NOT_EXIST(4001, "订单不存在"),
    
    /**
     * 订单已支付
     */
    ORDER_ALREADY_PAID(4002, "订单已支付"),
    
    /**
     * 订单已取消
     */
    ORDER_ALREADY_CANCELLED(4003, "订单已取消"),
    
    /**
     * 订单已过期
     */
    ORDER_EXPIRED(4004, "订单已过期"),
    
    /**
     * 锁单已过期
     */
    LOCK_EXPIRED(4005, "锁单已过期");
    
    private final int code;
    private final String message;
    
    HttpStatus(int code, String message) {
        this.code = code;
        this.message = message;
    }
    
    public int getCode() {
        return code;
    }
    
    public String getMessage() {
        return message;
    }
}
