package org.example.springaiagentdemo.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;

public class MyLoggingAdvisor implements CallAdvisor {
    private static final Logger log =
            LoggerFactory.getLogger(MyLoggingAdvisor.class);
    @Override
    public ChatClientResponse adviseCall(ChatClientRequest request,
                                         CallAdvisorChain chain) {

        long start = System.currentTimeMillis();

        ChatClientResponse response =
                chain.nextCall(request);
        long end = System.currentTimeMillis();

        ChatResponse chatResponse = response.chatResponse();

        if (chatResponse != null) {

            ChatResponseMetadata metadata = chatResponse.getMetadata();
            Usage usage = metadata.getUsage();

            log.info("Model : {}", metadata.getModel());

            log.info("RequestId : {}", metadata.getId());

            log.info("========== AI Response ==========");
            log.info("Model            : {}", metadata.getModel());
            log.info("Request Id       : {}", metadata.getId());
            log.info("Prompt Tokens    : {}", usage.getPromptTokens());
            log.info("CompletionTokens : {}", usage.getCompletionTokens());
            log.info("Total Tokens     : {}", usage.getTotalTokens());
            log.info("Elapsed          : {} ms", end - start);
            log.info("=================================");

        }

        return response;
    }

    @Override
    public String getName() {
        return "MyLoggingAdvisor";
    }

    @Override
    public int getOrder() {
        return -1;
    }
}