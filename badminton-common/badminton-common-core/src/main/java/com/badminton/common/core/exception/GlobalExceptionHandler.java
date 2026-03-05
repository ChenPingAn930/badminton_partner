package com.badminton.common.core.exception;

import com.badminton.common.core.constant.HttpStatus;
import com.badminton.common.core.result.Result;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.stream.Collectors;

/**
 * 全局异常处理器
 * 统一捕获所有 Controller 层抛出的异常，返回标准 Result 格式
 * 
 * 工作原理：
 * 1. 使用@RestControllerAdvice 注解标记为全局异常处理器
 * 2. 通过@ExceptionHandler 注解指定要捕获的异常类型
 * 3. 当 Controller 中抛出指定类型的异常时，会自动被对应的方法处理
 * 4. 所有异常都转换为统一的 Result 格式返回，HTTP 状态码保持为 200
 * 
 * 为什么返回 200 而不是 500：
 * - Spring Boot 默认会将未处理的异常视为服务器错误，返回 HTTP 500 状态码
 * - 但我们的异常处理器会捕获异常并返回业务响应（Result.error()）
 * - 通过配置 server.error.whitelabel.enabled=false 可以禁用 Spring Boot 默认的错误页面
 * - 这样就不会显示 Spring Boot 的白色错误页面，而是显示我们自定义的 Result 响应
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    // 日志记录器，用于记录异常信息到日志
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    /**
     * 处理业务异常（BusinessException）
     * 这是我们在代码中主动抛出的业务相关异常
     * 
     * @param e 业务异常对象
     * @param request HTTP 请求对象，用于获取请求 URI
     * @return 统一错误响应，包含异常码和异常信息
     */
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(org.springframework.http.HttpStatus.OK)  // 强制设置 HTTP 状态码为 200
    public Result<Void> handleBusinessException(BusinessException e, HttpServletRequest request) {
        // 记录异常日志，包括异常信息和请求路径，方便排查问题
        log.error("业务异常：{}, 请求 URI: {}", e.getMessage(), request.getRequestURI());
        
        // 获取异常码，如果为空则使用默认的 ERROR(500)
        Integer code = e.getCode() != null ? e.getCode() : HttpStatus.ERROR.getCode();
        
        // 返回错误响应，code 可能是 500 也可能是其他业务错误码
        // 注意：这里的 code 是业务状态码，HTTP 状态码会被@ResponseStatus 强制设置为 200
        return Result.error(code, e.getMessage());
    }
    
    /**
     * 处理请求参数校验异常（@RequestBody 参数校验失败）
     * 当使用@Valid 或@Validated 注解校验@RequestBody 参数时，校验失败会抛出此异常
     * 
     * @param e 参数校验异常对象
     * @param request HTTP 请求对象
     * @return 统一错误响应，包含所有校验失败的字段信息
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request) {
        // 记录异常日志
        log.error("参数校验异常：{}, 请求 URI: {}", e.getMessage(), request.getRequestURI());
        
        // 提取所有校验失败的字段消息，用逗号分隔拼接
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)  // 获取字段的校验错误信息
                .collect(Collectors.joining(", "));  // 用逗号连接多个错误信息
        
        // 返回 400 错误码和校验失败信息
        return Result.error(HttpStatus.BAD_REQUEST, message);
    }
    
    /**
     * 处理请求参数绑定异常（表单数据绑定失败）
     * 当请求参数无法正确绑定到方法参数时抛出此异常
     * 
     * @param e 参数绑定异常对象
     * @param request HTTP 请求对象
     * @return 统一错误响应，包含绑定失败信息
     */
    @ExceptionHandler(BindException.class)
    public Result<Void> handleBindException(BindException e, HttpServletRequest request) {
        // 记录异常日志
        log.error("参数绑定异常：{}, 请求 URI: {}", e.getMessage(), request.getRequestURI());
        
        // 提取所有绑定失败的字段消息
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
        
        // 返回 400 错误码和绑定失败信息
        return Result.error(HttpStatus.BAD_REQUEST, message);
    }
    
    /**
     * 处理请求参数校验异常（@RequestParam 参数校验失败）
     * 当使用@Validated 注解校验@RequestParam 参数时，校验失败会抛出此异常
     * 
     * @param e 参数校验异常对象
     * @param request HTTP 请求对象
     * @return 统一错误响应，包含校验失败信息
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public Result<Void> handleConstraintViolationException(ConstraintViolationException e, HttpServletRequest request) {
        // 记录异常日志
        log.error("参数校验异常：{}, 请求 URI: {}", e.getMessage(), request.getRequestURI());
        
        // 提取所有违反的约束条件消息
        String message = e.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)  // 获取约束违反的错误信息
                .collect(Collectors.joining(", "));
        
        // 返回 400 错误码和校验失败信息
        return Result.error(HttpStatus.BAD_REQUEST, message);
    }
    
    /**
     * 处理请求方式不支持异常
     * 当客户端使用的 HTTP 方法（GET/POST/PUT/DELETE）不被接口支持时抛出
     * 
     * @param e 请求方式不支持异常对象
     * @param request HTTP 请求对象
     * @return 统一错误响应，提示不支持的请求方式
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Result<Void> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e, HttpServletRequest request) {
        // 记录异常日志
        log.error("请求方式不支持：{}, 请求 URI: {}", e.getMessage(), request.getRequestURI());
        
        // 返回 405 错误码和不支持的请求方式提示
        return Result.error(HttpStatus.METHOD_NOT_SUPPORTED, "不支持" + e.getMethod() + "请求方式");
    }
    
    /**
     * 处理运行时异常（RuntimeException）
     * 这是最通用的异常处理器，捕获所有未明确指定的运行时异常
     * 
     * @param e 运行时异常对象
     * @param request HTTP 请求对象
     * @return 统一错误响应，包含异常信息
     */
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException e, HttpServletRequest request) {
        // 记录异常日志，包括完整堆栈信息（第三个参数 e 会输出堆栈）
        log.error("运行时异常：{}, 请求 URI: {}", e.getMessage(), request.getRequestURI(), e);
        
        // 返回 500 错误码和异常信息
        // 注意：这里返回的 code=500 是业务状态码，HTTP 状态码仍然是 200
        return Result.error(HttpStatus.ERROR, e.getMessage());
    }
    
    /**
     * 处理系统异常（Exception）
     * 这是最后的防线，捕获所有未被上述处理器捕获的检查型异常
     * 
     * @param e 系统异常对象
     * @param request HTTP 请求对象
     * @return 统一错误响应，隐藏具体异常信息以避免泄露系统细节
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e, HttpServletRequest request) {
        // 记录异常日志，包括完整堆栈信息
        log.error("系统异常：{}, 请求 URI: {}", e.getMessage(), request.getRequestURI(), e);
        
        // 返回 500 错误码和通用错误信息
        // 不直接返回 e.getMessage() 是为了避免暴露系统内部实现细节
        return Result.error(HttpStatus.ERROR, "系统内部错误");
    }
}
