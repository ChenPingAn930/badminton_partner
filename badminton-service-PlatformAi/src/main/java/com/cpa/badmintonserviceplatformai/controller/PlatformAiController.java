package com.cpa.badmintonserviceplatformai.controller;

import com.badminton.common.core.dto.UserDTO;
import com.badminton.common.core.result.Result;
import com.cpa.badmintonserviceplatformai.domain.dto.AiSearchPostRequestDTO;
import com.cpa.badmintonserviceplatformai.domain.dto.AiServiceRequestDTO;
import com.cpa.badmintonserviceplatformai.domain.vo.AiSearchPostResponseVO;
import com.cpa.badmintonserviceplatformai.domain.vo.AiServiceResponseVO;
import com.cpa.badmintonserviceplatformai.domain.vo.ChatMessageDetailVO;
import com.cpa.badmintonserviceplatformai.domain.vo.ChatSessionVO;
import com.cpa.badmintonserviceplatformai.domain.vo.TextPolishResponseVO;
import com.cpa.badmintonserviceplatformai.entity.ChatMessage;
import com.cpa.badmintonserviceplatformai.feign.UserFeignClient;
import com.cpa.badmintonserviceplatformai.service.AiSearchPostService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * PlatformAi平台AI模块
 */
@RestController
@RequestMapping("/client/AI")
@RequiredArgsConstructor
@Slf4j
public class PlatformAiController {

    // 设计意图：使用 ThreadLocal 在同一线程内传递 userId，
    // 因为 Spring AI 的 MessageChatMemoryAdvisor 在处理消息时会丢失 UserMessage 的 metadata
    public static final ThreadLocal<Long> USER_ID_CONTEXT = new ThreadLocal<>();

    private final ChatClient polishClient;
    
    private final ChatClient AIserviceClient;
    
    private final UserFeignClient userFeignClient;
    
    private final com.cpa.badmintonserviceplatformai.service.ChatMessageService chatMessageService;
    
    private final AiSearchPostService aiSearchPostService;

    /**
     * 文本润色接口
     * 接口路径：POST /client/AI/polish
     */
    @RequestMapping("/polish")
    public TextPolishResponseVO TextPolish(@RequestParam(defaultValue = "生成一段关于羽毛球邀请的文本") String message) {
        System.out.println("收到请求，message: " + message);
        String result = polishClient
                .prompt(message) // 传入user提示词
                .call() // 同步请求，会等待AI全部输出完才返回结果
                .content(); //返回响应内容
        System.out.println("AI回复: " + result);
        //封装响应数据
        TextPolishResponseVO responseVO = new TextPolishResponseVO();
        responseVO.setOriginalText(message);
        responseVO.setPolishedText(result);
        return responseVO;
    }

    /**
     * AI服务接口
     * 接口路径：POST /client/AI/AIservice
     * @param request 请求参数，包含消息内容和会话ID
     * @return AI回复结果
     */
    @PostMapping("/AIservice")
    public Result<AiServiceResponseVO> aiService(@RequestBody AiServiceRequestDTO request, HttpServletRequest httpRequest) {
        log.info("智能客服收到请求，message: {}, chatid: {}", request.getMessage(), request.getChatid());
        try {
            // 获取用户ID
            Long userId = getUserIdFromRequest(httpRequest);
            
            if (userId == null) {
                return Result.error("用户未登录");
            }
            
            // 将 userId 存入 ThreadLocal，供 DatabaseChatMemory 使用
            USER_ID_CONTEXT.set(userId);
            log.info("已将 userId 存入 ThreadLocal 上下文: {}", userId);

            // 调用AI客户端进行对话，使用会话ID保持上下文
            String result = AIserviceClient
                    .prompt(request.getMessage())
                    .advisors(a -> a.param("chat_memory_conversation_id", request.getChatid()))
                    .call()
                    .content();
            log.info("AI回复: {}", result);
            // 封装响应数据
            AiServiceResponseVO responseVO = new AiServiceResponseVO();
            responseVO.setResponse(result);
            return Result.success(responseVO);
        } finally {
            // 清理 ThreadLocal，防止线程池复用导致的数据污染
            USER_ID_CONTEXT.remove();
            log.info("已清理 ThreadLocal 上下文");
        }
    }

    /**
     * 获取聊天列表接口
     * @return 当前用户ID的聊天列表按照更新时间降序排列
     */
    @GetMapping("/chat-list")
    public Result<List<ChatSessionVO>> getChatList(HttpServletRequest httpRequest) {
        log.info("获取聊天列表请求");
        try {
            // 获取用户ID
            Long userId = getUserIdFromRequest(httpRequest);
            
            if (userId == null) {
                return Result.error("用户未登录");
            }
            
            // 查询用户的聊天会话列表
            List<ChatMessage> messages = chatMessageService.getUserChatSessions(userId);
            
            // 将消息按sessionId分组，提取每个会话的最后一条消息
            Map<String, ChatMessage> sessionMap = messages.stream()
                    .collect(Collectors.toMap(
                            ChatMessage::getSessionId,
                            message -> message,
                            (existing, replacement) -> existing // 保留第一个（最新的）
                    ));
            
            // 转换为VO对象并按更新时间降序排列
            List<ChatSessionVO> chatSessions = sessionMap.values().stream()
                    .map(message -> {
                        ChatSessionVO vo = new ChatSessionVO();
                        vo.setSessionId(message.getSessionId());
                        vo.setLastMessage(message.getContent());
                        vo.setUpdatedAt(message.getUpdatedAt());
                        return vo;
                    })
                    .sorted((a, b) -> b.getUpdatedAt().compareTo(a.getUpdatedAt()))
                    .collect(Collectors.toList());
            
            log.info("获取聊天列表成功，userId={}, 会话数量={}", userId, chatSessions.size());
            return Result.success(chatSessions);
        } catch (Exception e) {
            log.error("获取聊天列表失败: {}", e.getMessage(), e);
            return Result.error("获取聊天列表失败");
        }
    }
    
    /**
     * 获取某个会话的聊天记录详情接口
     * 接口路径：GET /client/AI/chat-history/{chatid}
     * 
     * @param chatid 会话ID
     * @param httpRequest HTTP请求对象
     * @return 聊天记录详情列表，按时间升序排列
     */
    @GetMapping("/chat-history/{chatid}")
    public Result<List<ChatMessageDetailVO>> getChatHistory(
            @PathVariable("chatid") String chatid,
            HttpServletRequest httpRequest) {
        log.info("获取聊天历史记录请求，chatid: {}", chatid);
        try {
            // 获取用户ID
            Long userId = getUserIdFromRequest(httpRequest);
            
            if (userId == null) {
                return Result.error("用户未登录");
            }
            
            // 查询该会话的历史消息
            List<ChatMessage> messages = chatMessageService.getHistoryMessages(chatid);
            
            // 验证该会话是否属于当前用户
            if (!messages.isEmpty()) {
                Long messageUserId = messages.get(0).getUserId();
                if (messageUserId != null && !messageUserId.equals(userId)) {
                    log.warn("用户 {} 尝试访问不属于他的会话 {}", userId, chatid);
                    return Result.error("无权访问该会话");
                }
            }
            
            // 转换为VO对象
            List<ChatMessageDetailVO> chatHistory = messages.stream()
                    .map(message -> {
                        ChatMessageDetailVO vo = new ChatMessageDetailVO();
                        vo.setId(message.getId());
                        vo.setRole(message.getRole());
                        vo.setContent(message.getContent());
                        vo.setCreatedAt(message.getCreatedAt());
                        return vo;
                    })
                    .collect(Collectors.toList());
            
            log.info("获取聊天历史记录成功，chatid={}, 消息数量={}", chatid, chatHistory.size());
            return Result.success(chatHistory);
        } catch (Exception e) {
            log.error("获取聊天历史记录失败，chatid: {}, 错误: {}", chatid, e.getMessage(), e);
            return Result.error("获取聊天历史记录失败");
        }
    }
    
    /**
     * 从请求中获取用户ID
     * 
     * @param httpRequest HTTP请求对象
     * @return 用户ID，如果未登录则返回null
     */
    private Long getUserIdFromRequest(HttpServletRequest httpRequest) {
        // 从请求头获取 userKey（网关透传）
        String userKey = httpRequest.getHeader("X-User-Key");
        Long userId = null;
        
        if (userKey != null && !userKey.isEmpty()) {
            try {
                // 通过 userKey 查询用户信息获取 userId
                UserDTO userDTO = userFeignClient.getUserByUserKey(userKey);
                if (userDTO != null) {
                    userId = userDTO.getId();
                    log.info("通过 userKey 查询到用户ID: {}", userId);
                } else {
                    log.warn("未找到 userKey 对应的用户: {}", userKey);
                }
            } catch (Exception e) {
                log.error("查询用户信息失败: {}", e.getMessage(), e);
            }
        } else {
            log.debug("请求头中未携带 X-User-Key");
        }
        
        return userId;
    }
    
    /**
     * AI搜索帖子接口
     * 接口路径：POST /client/AI/search-posts
     */
    @PostMapping("/search-posts")
    public Result<AiSearchPostResponseVO> searchPosts(
            @RequestBody AiSearchPostRequestDTO request,
            HttpServletRequest httpRequest) {
        log.info("AI搜索帖子请求，query={}", request.getQuery());
        try {
            Long userId = getUserIdFromRequest(httpRequest);
            if (userId == null) {
                return Result.error("用户未登录");
            }
            // 直接调用服务层，利用 Spring AI 的工具调用能力完成搜索
            AiSearchPostResponseVO responseVO = aiSearchPostService.searchPosts(request.getQuery());
            return Result.success(responseVO);
        } catch (Exception e) {
            log.error("AI搜索帖子失败: {}", e.getMessage(), e);
            return Result.error("AI搜索失败: " + e.getMessage());
        }
    }
}
