package org.example.springaiagentdemo.framework.advisor.api;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;

public interface MyAdvisor {

    ChatClientResponse advise(
            ChatClientRequest request,
            MyAdvisorChain chain);

}