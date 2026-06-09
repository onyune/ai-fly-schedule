package com.nhnacademy.aiflyschedule.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class FunctionCallTestService {
    private final ChatClient chatClient;

    public FunctionCallTestService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String testFunctionCalling(String question) {
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
