package com.nhnacademy.aiflyschedule.config;

import com.nhnacademy.aiflyschedule.callback.LoggingCallback;
import com.nhnacademy.aiflyschedule.tool.AirlineInfoTool;
import com.nhnacademy.aiflyschedule.tool.AirportInfoTool;
import com.nhnacademy.aiflyschedule.tool.FlightSearchTool;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@RequiredArgsConstructor
public class ChatClientConfig {
    private final LoggingCallback loggingCallback;
    /**
     * Ollama ChatClient.Builder
     */
    @Bean
    @Primary
    public ChatClient.Builder ollamaChatClientBuilder(
            @Qualifier("ollamaChatModel") ChatModel ollamaChatModel, FlightSearchTool flightSearchTool,
            AirportInfoTool airportInfoTool,
            AirlineInfoTool airlineInfoTool) {
        return ChatClient.builder(ollamaChatModel)
                .defaultSystem("답변은 무조건 한국어로 해줘")
                .defaultTools(flightSearchTool, airportInfoTool, airlineInfoTool)
                .defaultAdvisors(new SimpleLoggerAdvisor());
    }

    /**
     * Google GenAI ChatClient.Builder
     */
    @Bean
    public ChatClient.Builder geminiChatClientBuilder(
            @Qualifier("googleGenAiChatModel") ChatModel geminiGenAiChatModel){
        return ChatClient.builder(geminiGenAiChatModel);
    }
}
