package com.nhnacademy.aiflyschedule.service;

import com.nhnacademy.aiflyschedule.callback.LoggingCallback;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class MonitoredChatService {
    private final ChatClient chatClient;
    private final LoggingCallback loggingCallback;

    public MonitoredChatService(ChatClient.Builder builder, LoggingCallback loggingCallback) {
        this.chatClient = builder.build();
        this.loggingCallback = loggingCallback;
    }

    public String chatWithMonitoring(String userMessage){
        long startTime = System.currentTimeMillis();
        ChatResponse chatResponse = chatClient.prompt()
                .user(userMessage)
                .call()
                .chatResponse();
                
        loggingCallback.onResponse(userMessage, chatResponse, System.currentTimeMillis() - startTime);
        
        return chatResponse.getResult().getOutput().getText();
    }
}
