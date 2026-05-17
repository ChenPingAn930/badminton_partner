package com.cpa.badmintonserviceplatformai.controller;

import com.cpa.badmintonserviceplatformai.domain.vo.TextPolishResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

/**
 * AI文本润色控制器
 */
@RestController
@RequestMapping("/client/AI")
@RequiredArgsConstructor
public class TextPolishController {

    private final ChatClient polishClient;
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
}
