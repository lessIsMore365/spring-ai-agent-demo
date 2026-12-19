package org.example.springaiagentdemo.advisor;

import org.example.springaiagentdemo.memory.MyChatMemory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;

import java.util.ArrayList;
import java.util.List;

public class MyMemoryAdvisor implements CallAdvisor {
    public static final String CONVERSATION_ID =
            "conversationId";
    public static final String DEFAULT_CONVERSATION_ID = "default";
    private final MyChatMemory chatMemory;


    public MyMemoryAdvisor(MyChatMemory chatMemory) {
        this.chatMemory = chatMemory;
    }

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {
        String conversationId =
                getConversationId(request);

        List<Message> history =
                chatMemory.get(conversationId);

        List<Message> messages =
                new ArrayList<>();

        messages.addAll(
                request.prompt().getSystemMessages()
        );

        messages.addAll(history);

        messages.add(
                request.prompt().getUserMessage()
        );

        Prompt newPrompt =
                Prompt.builder()
                        .messages(messages)
                        .build();

        ChatClientRequest newRequest =
                request.mutate()
                        .prompt(newPrompt)
                        .build();

        ChatClientResponse response =
                chain.nextCall(newRequest);


        UserMessage userMessage =
                request.prompt().getUserMessage();

        chatMemory.add(
                conversationId,
                userMessage
        );
        AssistantMessage assistantMessage =
                response.chatResponse()
                        .getResult()
                        .getOutput();

        chatMemory.add(
                conversationId,
                assistantMessage
        );

        return response;
    }

    @Override
    public String getName() {
        return getClass().getName();
    }

    @Override
    public int getOrder() {
        return 0;
    }


    private String getConversationId(
            ChatClientRequest request) {

        return (String) request.context()
                .getOrDefault(
                        CONVERSATION_ID,
                        DEFAULT_CONVERSATION_ID
                );
    }


}
