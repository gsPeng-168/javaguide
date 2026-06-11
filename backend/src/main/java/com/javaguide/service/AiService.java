package com.javaguide.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String chat(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    public String generateAnswer(String question) {
        String prompt = String.format("""
            请针对以下Java面试问题给出详细、专业的回答：
            问题：%s
            
            要求：
            1. 回答要准确、全面
            2. 包含代码示例（如果适用）
            3. 说明关键知识点
            4. 给出实际应用场景
            """, question);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    public String explainKnowledge(String topic) {
        String prompt = String.format("""
            请详细讲解以下Java相关知识：
            主题：%s
            
            要求：
            1. 从基础概念讲起
            2. 包含核心原理
            3. 给出使用示例
            4. 说明最佳实践
            5. 指出常见陷阱
            """, topic);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    public String mockInterview(String category, String difficulty) {
        String prompt = String.format("""
            请作为面试官，出一道%s难度的%s面试题，并给出参考答案。
            
            要求：
            1. 题目要真实、有代表性
            2. 参考答案要详细
            3. 说明这道题考察的知识点
            """, difficulty, category);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
