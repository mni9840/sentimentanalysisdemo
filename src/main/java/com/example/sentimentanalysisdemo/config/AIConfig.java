package com.example.sentimentanalysisdemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import com.example.sentimentanalysisdemo.service.Assistant;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import lombok.AllArgsConstructor;

@Configuration
@AllArgsConstructor
public class AIConfig {
    private final Environment environment;

    @Bean
    public ChatModel chatModel() {
        ChatModel chatModel = OpenAiChatModel.builder()
        .apiKey(environment.getProperty("open-ai.api.key"))
        .modelName(environment.getProperty("open-ai.chat.model.name"))
        .logRequests(true)
        .logResponses(true)
        .build();
        return chatModel;
    }

    @Bean
    public Assistant assistant() {
        return AiServices.builder(Assistant.class)
        .chatModel(chatModel())
        .build();
    }

}
