package com.cpa.badmintonserviceplatformai.config;

import com.cpa.badmintonserviceplatformai.Constant.AIsearchSystem;
import com.cpa.badmintonserviceplatformai.Constant.AiServiceSystem;
import com.cpa.badmintonserviceplatformai.Constant.PolishSystem;
import com.cpa.badmintonserviceplatformai.tools.CourtTools;
import com.cpa.badmintonserviceplatformai.tools.GameTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringAiConfig {
    
    /**
     * 文本润色客户端（不需要持久化）
     */
    @Bean
    public ChatClient polishClient(ChatModel chatModel) {
        return ChatClient.builder(chatModel)
                .defaultSystem(PolishSystem.Polish_SYSTEM)
                .build();
    }
    
    /**
     * 智能客服客户端（使用数据库持久化的聊天记忆）
     */
    @Bean
    public ChatClient AIserviceClient(ChatModel chatModel, DatabaseChatMemory databaseChatMemory, 
                                      CourtTools courtTools, GameTools gameTools) {
        return ChatClient.builder(chatModel)
                .defaultSystem(AiServiceSystem.AI_SERVICE_SYSTEM) // 使用智能客服提示词
                .defaultAdvisors(new MessageChatMemoryAdvisor(databaseChatMemory)) // 使用数据库持久化
                .defaultTools(courtTools, gameTools) // 注册工具
                .build();
    }

    /**
     * 智能搜索客户端（使用数据库持久化的聊天记忆）
     */
    @Bean
    public ChatClient AIsearchClient(ChatModel chatModel, DatabaseChatMemory databaseChatMemory,
                                      CourtTools courtTools, GameTools gameTools) {
        return ChatClient.builder(chatModel)
                .defaultSystem(AIsearchSystem.SEARCH_POST_QUERY_PROMPT) // 使用智能客服提示词
                .defaultTools(courtTools, gameTools) // 注册工具
                .build();
    }
}
