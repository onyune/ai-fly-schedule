package com.nhnacademy.aiflyschedule.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SimpleChatService {
    private final ChatClient ollamaChatClient;
    private final ChatClient geminiChatClient;

    public SimpleChatService(ChatClient.Builder ollamaChatClient, ChatClient.Builder geminiChatClient) {
        this.ollamaChatClient = ollamaChatClient.build();
        this.geminiChatClient = geminiChatClient.build();
    }

    /**
     * Ollama를 이용한 질문
     * @param question 사용자 질문
     * @return AI 답변
     */
    public String askOllama(String question){
        return ollamaChatClient.prompt()
                .user(question) // 사용자 질문 설정
                .call() // LLM 호출
                .content(); // ChatResponse 에서 텍스트 내용만 추출
    }

    /**
     * Google GenAI를 이용한 질문
     * @param question 사용자 질문
     * @return AI 답변
     */
    public String askGemini(String question){
        return geminiChatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
