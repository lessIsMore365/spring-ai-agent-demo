package org.example.springaiagentdemo.framework.advisor.model;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;

public interface MyModelInvoker {

    ChatClientResponse call(
            ChatClientRequest request);

}
