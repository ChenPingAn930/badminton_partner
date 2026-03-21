package com.badminton.service.user.WebSocket;

import com.badminton.common.security.jwt.JwtUtil;
import com.badminton.common.security.util.UserQueryUtil;
import com.badminton.service.user.service.UserOnlineService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentHashMap;

// 这个注解表示：这是一个 WebSocket 服务，前端连接的地址是 ws://你的服务器IP/websocket?token=xxx
@ServerEndpoint("/websocket")
// 把这个类交给Spring管理，让它能自动运行
@Component
@Slf4j  // Lombok 提供的 SLF4J 日志注解
public class WebSocketServer {

    // 静态变量存储 ApplicationContext，用于手动获取 Bean
    private static org.springframework.context.ApplicationContext applicationContext;
    
    // 注入 UserOnlineService（用于更新数据库中的心跳时间）
    @Autowired
    private UserOnlineService userOnlineService;
    
    // 注入 JWT 工具类（用于解析 token 获取用户ID）
    @Autowired
    private JwtUtil jwtUtil;
    
    // 注入用户查询工具类（用于从 token 获取用户信息）
    @Autowired
    private UserQueryUtil userQueryUtil;
    
    // 核心容器：存储 在线用户ID 和 对应的 WebSocket 连接
    // ConcurrentHashMap 是线程安全的，多用户同时连接也不会出问题
    private static ConcurrentHashMap<Long, Session> onlineUsers = new ConcurrentHashMap<>();

    // -------------------------- 1. 前端建立连接时触发 --------------------------
    @OnOpen
    public void onOpen(
            // Session：当前用户的 WebSocket 连接对象，相当于"通话管道"
            Session session
    ) {
        log.info("WebSocket 连接请求，URI: {}", session.getRequestURI());
        
        // 1. 从 Session 的 URI 中获取 token 参数
        String token = getTokenFromSession(session);
        log.info("从 URL 中获取到的 token: {}", token != null ? token.substring(0, Math.min(50, token.length())) + "..." : "null");

        if (token == null || token.trim().isEmpty()) {
            log.warn("WebSocket 连接失败：token 为空");
            // 不主动关闭，让 Tomcat 处理，避免产生额外异常
            return;
        }
        
        // 2. ✅ 使用工具类解析 token 获取真实的 userId（防止伪造）
        Long userId;
        try {
            // 如果 userQueryUtil 为 null，从 ApplicationContext 获取
            UserQueryUtil queryUtil = userQueryUtil;
            if (queryUtil == null && applicationContext != null) {
                queryUtil = applicationContext.getBean(UserQueryUtil.class);
            }
            
            if (queryUtil == null) {
                log.error("无法获取 UserQueryUtil 实例");
                return;
            }
            
            userId = queryUtil.getUserIdFromToken(token);
            log.info("Token 解析成功，userId: {}", userId);
        } catch (Exception e) {
            log.warn("WebSocket 连接失败：token 无效，{}", e.getMessage());
            log.debug("Token 详情：{}", token);
            // 不主动关闭，让 Tomcat 处理
            return;
        }
        
        // 3. 把用户ID 和连接对象存到容器里，方便后续给这个用户发消息
        onlineUsers.put(userId, session);
        log.info("用户{}连接成功，当前在线人数：{}", userId, onlineUsers.size());
    
        // 4. 【已实现】更新数据库中的用户在线状态为 1（在线）
        try {
            // 如果 userOnlineService 为 null，从 ApplicationContext 获取
            UserOnlineService service = userOnlineService;
            if (service == null && applicationContext != null) {
                service = applicationContext.getBean(UserOnlineService.class);
            }
            
            if (service != null) {
                service.updateOnlineStatus(userId, 1);
                log.debug("用户{}的在线状态已更新为在线", userId);
            } else {
                log.warn("无法获取 UserOnlineService，跳过在线状态更新");
            }
        } catch (Exception e) {
            log.error("更新用户{}在线状态失败", userId, e);
        }
    }

    // -------------------------- 2. 前端断开连接时触发 --------------------------
    @OnClose
    public void onClose(Session session) {
        // 1. 从 Session 获取 userId
        Long userId = getUserIdFromSession(session);
        if (userId == null) {
            return;
        }
        
        // 2. 从容器中移除这个用户的连接（管道断了，就不用留着了）
        onlineUsers.remove(userId);
        log.info("用户{}下线了，当前在线人数：{}", userId, onlineUsers.size());
    
        // 3. 【已实现】更新数据库中的用户在线状态为 0（离线）
        try {
            // 如果 userOnlineService 为 null，从 ApplicationContext 获取
            UserOnlineService service = userOnlineService;
            if (service == null && applicationContext != null) {
                service = applicationContext.getBean(UserOnlineService.class);
            }
            
            if (service != null) {
                service.updateOnlineStatus(userId, 0);
                log.debug("用户{}的在线状态已更新为离线", userId);
            } else {
                log.warn("无法获取 UserOnlineService，跳过在线状态更新");
            }
        } catch (Exception e) {
            log.error("更新用户{}在线状态失败", userId, e);
        }
    }

    // -------------------------- 3. 接收前端发送的心跳/消息 --------------------------
    @OnMessage
    public void onMessage(
            // 前端发来的消息内容（比如心跳消息："heartbeat"）
            String message,
            Session session
    ) {
        // 1. 从 Session 获取真实的 userId（从 token 解析出来的）
        Long userId = getUserIdFromSession(session);
        if (userId == null) {
            log.warn("收到消息但用户未认证，忽略");
            return;
        }
        
        // 2. 判断是不是心跳消息
        if ("heartbeat".equals(message)) {
            log.debug("收到用户{}的心跳，更新最后心跳时间", userId);
            // 3. 调用 Service 方法，更新数据库中的最后心跳时间
            try {
                // 如果 userOnlineService 为 null，从 ApplicationContext 获取
                UserOnlineService onlineService = userOnlineService;
                if (onlineService == null && applicationContext != null) {
                    onlineService = applicationContext.getBean(UserOnlineService.class);
                }
                
                if (onlineService == null) {
                    log.error("无法获取 UserOnlineService 实例");
                    return;
                }
                
                onlineService.updateLastHeartbeatTime(userId);
                log.debug("用户{}的心跳时间已更新", userId);
                
                // 4. 【新增】响应 heartbeat_ack，让前端知道连接还通着
                session.getBasicRemote().sendText("heartbeat_ack");
                log.trace("已向用户{}发送心跳确认", userId);
            } catch (IOException e) {
                log.error("给用户{}发送心跳响应失败", userId, e);
            } catch (Exception e) {
                log.error("更新用户{}心跳时间失败", userId, e);
            }
            return;
        }

        // 如果不是心跳，就是普通消息（比如用户发的聊天内容）
        log.info("收到用户{}的消息：{}", userId, message);
        // 这里可以扩展：比如转发消息给其他用户
    }

    // -------------------------- 4. 连接出错时触发 --------------------------
    @OnError
    public void onError(Session session, Throwable error) {
        // 判断是否是常见的网络断开错误
        String errorMsg = error.getMessage();
        if (errorMsg != null && (
            errorMsg.contains("你的主机中的软件中止了一个已建立的连接") ||
            errorMsg.contains("远程主机强迫关闭了一个连接") ||
            errorMsg.contains("Connection reset") ||
            errorMsg.contains("Broken pipe")
        )) {
            // 这些是正常的网络现象，只记录 INFO 级别
            log.info("WebSocket 连接断开（正常现象）：{}", errorMsg);
        } else {
            // 其他错误才记录为 ERROR
            log.error("WebSocket 连接出错，错误原因：{}", error.getMessage(), error);
        }
    }
    
    // -------------------------- 辅助方法 --------------------------
    
    /**
     * 从 Session 中获取 token
     */
    private String getTokenFromSession(Session session) {
        try {
            // 从 URI 查询参数中获取 token: ws://localhost:8080/websocket?token=xxx
            String queryString = session.getRequestURI().getQuery();
            if (queryString == null || queryString.isEmpty()) {
                return null;
            }
            
            // 解析查询参数
            String[] params = queryString.split("&");
            for (String param : params) {
                String[] keyValue = param.split("=");
                if (keyValue.length == 2 && "token".equals(keyValue[0])) {
                    // URL 解码并返回 token
                    return URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8.toString());
                }
            }
        } catch (Exception e) {
            log.error("从 Session 中获取 token 失败", e);
        }
        return null;
    }
    
    /**
     * 从 Session 中获取 userId（通过解析 token）
     */
    private Long getUserIdFromSession(Session session) {
        String token = getTokenFromSession(session);
        log.debug("从 Session 中获取 token：{}", token);
        if (token == null) {
            return null;
        }
        
        try {
            // 使用用户属性存储 userId，避免重复解析
            Long userId = (Long) session.getUserProperties().get("userId");
            if (userId != null) {
                return userId;
            }
            
            // 第一次获取，需要解析 token
            // 如果 userQueryUtil 为 null，说明是通过 Tomcat 创建的实例，需要从 ApplicationContext 获取
            UserQueryUtil queryUtil = userQueryUtil;
            if (queryUtil == null && applicationContext != null) {
                queryUtil = applicationContext.getBean(UserQueryUtil.class);
            }
            
            if (queryUtil == null) {
                log.error("无法获取 UserQueryUtil 实例");
                return null;
            }
            
            userId = queryUtil.getUserIdFromToken(token);
            session.getUserProperties().put("userId", userId);
            return userId;
        } catch (Exception e) {
            log.error("解析 token 获取 userId 失败", e);
            return null;
        }
    }
    
    /**
     * 关闭 Session 并记录日志（仅在必要时使用）
     */
    private void closeSession(Session session, String reason) {
        if (session == null || !session.isOpen()) {
            return; // 已经关闭，不需要重复关闭
        }
        
        try {
            // 使用异步关闭，设置一个较短的超时时间
            session.getAsyncRemote().sendText(reason, result -> {
                if (result.isOK()) {
                    log.debug("发送关闭消息成功");
                } else {
                    Throwable throwable = result.getException();
                    String errorMsg = throwable != null ? throwable.getMessage() : "未知错误";
                    log.debug("发送关闭消息失败：{}", errorMsg);
                }
            });
            // 等待一小段时间再关闭，给客户端反应时间
            Thread.sleep(100);
            session.close();
        } catch (IOException e) {
            // 连接可能已经断开，这是正常现象，不记录日志
            log.trace("关闭 WebSocket 连接时 IO 异常（可忽略）：{}", e.getMessage());
        } catch (InterruptedException e) {
            // 线程被中断，恢复中断状态
            Thread.currentThread().interrupt();
            log.trace("关闭 WebSocket 连接时被中断");
        } catch (Exception e) {
            // 其他异常才记录
            log.warn("关闭 WebSocket 连接时发生异常：{}", e.getMessage());
        }
    }

    /**
     * 设置 ApplicationContext（Spring 启动时自动调用）
     */
    @Autowired
    public void setApplicationContext(org.springframework.context.ApplicationContext context) {
        WebSocketServer.applicationContext = context;
    }
    
    // -------------------------- 5. 给指定用户发消息（核心工具方法） --------------------------
    /**
     * 给指定用户推送消息（比如"约球已取消"通知）
     * @param userId 要发送的用户ID
     * @param message 要发送的消息内容
     */
    public static void sendMessageToUser(Long userId, String message) {
        // 1. 从容器中找到这个用户的连接（管道）
        Session session = onlineUsers.get(userId);
        if (session == null) {
            log.warn("用户{}不在线，无法推送消息", userId);
            // 【可选】用户不在线时，把消息存到数据库（对应原方案的离线消息持久化）
            // messageService.saveOfflineMessage(userId, message);
            return;
        }
        
        // 加锁保护：确保同一时间只有一个线程访问这个 Session（解决并发安全问题）
        synchronized (session) {
            try {
                // 双重检查：连接是否还开着（高并发下很重要）
                if (!session.isOpen()) {
                    log.warn("用户{}的 WebSocket 连接已关闭，清理连接记录", userId);
                    onlineUsers.remove(userId);
                    return;
                }
                
                // 2. 通过连接给用户发消息（前端能实时收到）
                session.getBasicRemote().sendText(message);
                log.info("给用户{}推送消息成功：{}", userId, message);
            } catch (IOException e) {
                // 发送失败的容错处理
                log.error("给用户{}推送消息失败", userId, e);
                // 发送失败说明连接已损坏，从容器中移除
                onlineUsers.remove(userId);
                // 【可选】失败后也把消息存到数据库
                // messageService.saveOfflineMessage(userId, message);
            }
        }
    }
}
