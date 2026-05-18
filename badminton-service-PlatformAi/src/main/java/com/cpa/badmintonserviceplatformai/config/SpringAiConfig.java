package com.cpa.badmintonserviceplatformai.config;

import com.cpa.badmintonserviceplatformai.Constant.PolishSystem;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringAiConfig {
    @Bean
    public ChatMemory chatMemory() {
        return new InMemoryChatMemory();
    }
    
    @Bean
    public ChatClient polishClient(ChatModel chatModel) {
        return ChatClient.builder(chatModel)
                .defaultSystem(PolishSystem.Polish_SYSTEM)
                .build();
    }

    @Bean
    public ChatClient AIserviceClient(ChatModel chatModel, ChatMemory chatMemory) {
        return ChatClient.builder(chatModel)
                .defaultSystem(PolishSystem.Polish_SYSTEM)
                .defaultAdvisors(new MessageChatMemoryAdvisor(chatMemory))
                .build();
    }
}
