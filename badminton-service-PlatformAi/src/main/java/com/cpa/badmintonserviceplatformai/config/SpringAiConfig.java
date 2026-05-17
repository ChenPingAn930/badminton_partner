package com.cpa.badmintonserviceplatformai.config;

import com.cpa.badmintonserviceplatformai.Constant.PolishSystem;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringAiConfig {
    
//    @Bean
//    public ChatClient polishClient(ChatModel chatModel) {
//        return ChatClient.builder(chatModel)
//                .defaultSystem(PolishSystem.Polish_SYSTEM)
//                .build();
//    }
}
