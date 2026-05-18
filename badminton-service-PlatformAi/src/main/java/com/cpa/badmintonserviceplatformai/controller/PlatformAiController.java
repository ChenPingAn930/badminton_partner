package com.cpa.badmintonserviceplatformai.controller;

import com.badminton.common.core.result.Result;
import com.cpa.badmintonserviceplatformai.domain.dto.AiServiceRequestDTO;
import com.cpa.badmintonserviceplatformai.domain.vo.AiServiceResponseVO;
import com.cpa.badmintonserviceplatformai.domain.vo.TextPolishResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.web.bind.annotation.*;

/**
 * PlatformAi平台AI模块
 */
@RestController
@RequestMapping("/client/AI")
@RequiredArgsConstructor
public class PlatformAiController {

    private final ChatClient polishClient;
    
    private final ChatClient AIserviceClient;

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
    public Result<AiServiceResponseVO> aiService(@RequestBody AiServiceRequestDTO request) {
        System.out.println("智能客服收到请求，message: " + request.getMessage() + ", chatid: " + request.getChatid());
        // 调用AI客户端进行对话，使用会话ID保持上下文
        String result = AIserviceClient
                .prompt()
                .user(request.getMessage()) // 传入用户消息
                .advisors(a -> a.param("AiServiceChat_memory_conversation_id", request.getChatid()))  // 传递会话ID参数
                .call() // 同步请求，等待AI完成响应
                .content(); // 获取响应内容
        System.out.println("AI回复: " + result);
        // 封装响应数据
        AiServiceResponseVO responseVO = new AiServiceResponseVO();
        responseVO.setResponse(result);
        return Result.success(responseVO);
    }
}
