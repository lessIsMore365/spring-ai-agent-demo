package org.example.springaiagentdemo.framework.advisor.model;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;

public class FakeModelInvoker implements MyModelInvoker {

    @Override
    public ChatClientResponse call(ChatClientRequest request) {

        System.out.println("====== Model Call ======");

        return ChatClientResponse.builder()
                .context(request.context())
                .build();

    }

}
