package com.badminton.service.user.WebSocket;

import com.badminton.service.user.service.UserOnlineService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

// 这个注解表示：这是一个 WebSocket 服务，前端连接的地址是 ws://你的服务器IP/websocket/用户ID
@ServerEndpoint("/websocket/{userId}")
// 把这个类交给Spring管理，让它能自动运行
@Component
@Slf4j  // Lombok 提供的 SLF4J 日志注解
public class WebSocketServer {

    // 注入 UserOnlineService（用于更新数据库中的心跳时间）
    @Autowired
    private UserOnlineService userOnlineService;
    
    // 核心容器：存储 在线用户ID 和 对应的 WebSocket 连接
    // ConcurrentHashMap 是线程安全的，多用户同时连接也不会出问题
    private static ConcurrentHashMap<Long, Session> onlineUsers = new ConcurrentHashMap<>();

    // -------------------------- 1. 前端建立连接时触发 --------------------------
    @OnOpen
    public void onOpen(
            // 获取前端传过来的用户ID（比如：123）
            @PathParam("userId") Long userId,
            // Session：当前用户的 WebSocket 连接对象，相当于"通话管道"
            Session session
    ) {
        // 1. 把用户ID 和连接对象存到容器里，方便后续给这个用户发消息
        onlineUsers.put(userId, session);
        log.info("用户{}上线了，当前在线人数：{}", userId, onlineUsers.size());
    
        // 2. 【已实现】更新数据库中的用户在线状态为 1（在线）
        try {
            userOnlineService.updateOnlineStatus(userId, 1);
            log.debug("用户{}的在线状态已更新为在线", userId);
        } catch (Exception e) {
            log.error("更新用户{}在线状态失败", userId, e);
        }
    }

    // -------------------------- 2. 前端断开连接时触发 --------------------------
    @OnClose
    public void onClose(@PathParam("userId") Long userId) {
        // 1. 从容器中移除这个用户的连接（管道断了，就不用留着了）
        onlineUsers.remove(userId);
        log.info("用户{}下线了，当前在线人数：{}", userId, onlineUsers.size());
    
        // 2. 【已实现】更新数据库中的用户在线状态为 0（离线）
        try {
            userOnlineService.updateOnlineStatus(userId, 0);
            log.debug("用户{}的在线状态已更新为离线", userId);
        } catch (Exception e) {
            log.error("更新用户{}在线状态失败", userId, e);
        }
    }

    // -------------------------- 3. 接收前端发送的心跳/消息 --------------------------
    @OnMessage
    public void onMessage(
            // 前端发来的消息内容（比如心跳消息："heartbeat"）
            String message,
            @PathParam("userId") Long userId
    ) {
        // 1. 判断是不是心跳消息
        if ("heartbeat".equals(message)) {
            log.debug("收到用户{}的心跳，更新最后心跳时间", userId);
            // 2. 调用 Service 方法，更新数据库中的最后心跳时间
            try {
                userOnlineService.updateLastHeartbeatTime(userId);
                log.debug("用户{}的心跳时间已更新", userId);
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
        // 打印错误信息，方便排查问题
        log.error("WebSocket 连接出错，错误原因：{}", error.getMessage(), error);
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
