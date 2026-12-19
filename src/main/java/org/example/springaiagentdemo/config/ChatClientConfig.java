package org.example.springaiagentdemo.config;

import org.example.springaiagentdemo.advisor.MyLoggingAdvisor;
import org.example.springaiagentdemo.advisor.MyMemoryAdvisor;
import org.example.springaiagentdemo.memory.InMemoryChatMemory;
import org.example.springaiagentdemo.prompt.PromptLoader;
import org.example.springaiagentdemo.prompt.PromptType;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder,
                                 PromptLoader promptLoader) {

        return builder
                .defaultSystem(
                        promptLoader.load(PromptType.JAVA_EXPERT)
                ).defaultAdvisors(
                        new MyLoggingAdvisor(),new MyMemoryAdvisor(new InMemoryChatMemory())
                )
                .build();
    }
}